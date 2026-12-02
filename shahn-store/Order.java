/**
 * An order for one customer with at most 5 lines (BR-04).
 * The status only moves NEW -> PAID -> SHIPPED, and can be cancelled
 * only while NEW or PAID (BR-05). There is no setter for the status.
 */
public class Order {

    private static final int MAX_LINES = 5;

    private final String orderNumber;
    private final Customer customer;
    private final OrderLine[] lines = new OrderLine[MAX_LINES];
    private int lineCount;
    private OrderStatus status;

    public Order(String orderNumber, Customer customer) {
        if (orderNumber == null || orderNumber.isBlank()) {
            throw new IllegalArgumentException("order number must not be blank");
        }
        if (customer == null) {
            throw new IllegalArgumentException("customer must not be null");
        }
        this.orderNumber = orderNumber;
        this.customer = customer;
        this.status = OrderStatus.NEW;
    }

    // ---- Business actions ----

    /**
     * Adds a line; allowed only while the order is NEW.
     * If a line with the same SKU already exists, its quantity is increased
     * instead of adding a second line. Otherwise at most 5 lines are allowed.
     */
    public void addLine(Product p, int quantity) {
        if (status != OrderStatus.NEW) {
            throw wrongMove("add line to");
        }
        // Validates the product and the 1 to 10 quantity before anything changes
        OrderLine newLine = new OrderLine(p, quantity);

        for (int i = 0; i < lineCount; i++) {
            OrderLine existing = lines[i];
            if (existing.getProduct().getSku().equals(p.getSku())) {
                // OrderLine is immutable, so replace it; the merged quantity is validated again
                lines[i] = new OrderLine(existing.getProduct(), existing.getQuantity() + quantity);
                return;
            }
        }

        if (lineCount >= MAX_LINES) {
            throw new IllegalStateException(
                    "cannot add more than " + MAX_LINES + " lines to order " + orderNumber);
        }
        lines[lineCount] = newLine;
        lineCount++;
    }

    /** NEW -> PAID. */
    public void pay() {
        if (status != OrderStatus.NEW) {
            throw wrongMove("pay");
        }
        status = OrderStatus.PAID;
    }

    /** PAID -> SHIPPED. */
    public void ship() {
        if (status != OrderStatus.PAID) {
            throw wrongMove("ship");
        }
        status = OrderStatus.SHIPPED;
    }

    /** NEW or PAID -> CANCELLED. */
    public void cancel() {
        if (status != OrderStatus.NEW && status != OrderStatus.PAID) {
            throw wrongMove("cancel");
        }
        status = OrderStatus.CANCELLED;
    }

    // ---- Calculations ----

    /** Sum of all line totals, in piastres. */
    public long subtotal() {
        long sum = 0;
        for (int i = 0; i < lineCount; i++) {
            sum += lines[i].lineTotal();
        }
        return sum;
    }

    /** Sum of the quantities on all lines. */
    public int totalUnits() {
        int units = 0;
        for (int i = 0; i < lineCount; i++) {
            units += lines[i].getQuantity();
        }
        return units;
    }

    // ---- Getters ----

    public String getOrderNumber() {
        return orderNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public OrderStatus getStatus() {
        return status;
    }

    // ---- Helpers ----

    private IllegalStateException wrongMove(String action) {
        return new IllegalStateException(
                "cannot " + action + " order " + orderNumber + " in status " + status);
    }
}
