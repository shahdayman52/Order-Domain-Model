/**
 * One line of an order: a single product and how many units of it (BR-03).
 * Immutable once created.
 */
public class OrderLine {

    private static final int MIN_QUANTITY = 1;
    private static final int MAX_QUANTITY = 10;

    private final Product product;
    private final int quantity;

    public OrderLine(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("product must not be null");
        }
        if (quantity < MIN_QUANTITY || quantity > MAX_QUANTITY) {
            throw new IllegalArgumentException(
                    "quantity must be from " + MIN_QUANTITY + " to " + MAX_QUANTITY + ", got " + quantity);
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    /** Line total in piastres = unit price × quantity. */
    public long lineTotal() {
        return product.getUnitPrice() * quantity;
    }
}
