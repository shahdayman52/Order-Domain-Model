public class Main {

    public static void main(String[] args) {
        Product earbuds = new Product("EAR-BT", "Bluetooth Earbuds", 120_000L);
        Product cable = new Product("CBL-1M", "USB-C Cable", 15_000L);
        Product charger = new Product("CHG-20W", "USB-C Charger", 45_000L);
        Product powerBank = new Product("PWR-10K", "Power Bank", 80_000L);

        Customer aya = new Customer("C-001", "Aya", "01012345678", true);
        Customer omar = new Customer("C-002", "Omar", "01198765432", false);

        Order o1 = new Order("O-1001", aya);
        o1.addLine(earbuds, 1);
        o1.addLine(cable, 2);
        o1.pay();

        Order o2 = new Order("O-1002", omar);
        o2.addLine(charger, 3);
        o2.addLine(cable, 2);
        o2.pay();
        o2.ship();

        Order o3 = new Order("O-1003", omar);
        o3.addLine(powerBank, 1);
        o3.cancel();

        Order o4 = new Order("O-1004", aya);
        o4.addLine(powerBank, 2);
        o4.addLine(charger, 1);
        o4.pay();

        Order[] orders = {o1, o2, o3, o4};
        Checkout[] checkouts = {
                new Checkout(new LoyaltyDiscount()),
                new Checkout(new BulkDiscount()),
                new Checkout(new LoyaltyDiscount()),
                new Checkout(new BulkDiscount())
        };

        int paidOrShipped = 0;
        int cancelled = 0;
        long revenue = 0L;
        long discounts = 0L;

        for (int i = 0; i < orders.length; i++) {
            Order order = orders[i];
            Checkout checkout = checkouts[i];
            long discount = checkout.discount(order);
            long total = checkout.total(order);

            System.out.println(order.getOrderNumber() + " | " + order.getStatus()
                    + " | " + checkout.getPolicy().getClass().getSimpleName()
                    + " | subtotal " + egp(order.subtotal())
                    + " | discount " + egp(discount)
                    + " | VAT " + egp(checkout.vat(order))
                    + " | total " + egp(total));

            if (order.getStatus() == OrderStatus.PAID || order.getStatus() == OrderStatus.SHIPPED) {
                paidOrShipped++;
                revenue = Math.addExact(revenue, total);
                discounts = Math.addExact(discounts, discount);
            } else if (order.getStatus() == OrderStatus.CANCELLED) {
                cancelled++;
            }
        }

        System.out.println("Paid or shipped: " + paidOrShipped
                + " | Cancelled: " + cancelled
                + " | Revenue: " + egp(revenue)
                + " | Discounts: " + egp(discounts));

        // Rule checks: each forbidden action is rejected inside the objects.
        try {
            o1.addLine(cable, 1);
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            o2.cancel();
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            Order fresh = new Order("O-1005", aya);
            fresh.addLine(cable, 12);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // Step 1 check: a valid product shows its data through getters only,
        // and an invalid one is refused by the constructor.
        System.out.println("Product: " + cable.getSku() + " | " + egp(cable.getUnitPrice()));
        try {
            new Product("CBL-1M", "USB-C Cable", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid product: " + e.getMessage());
        }
    }

    static String egp(long piastres) {
        return String.format("EGP %d.%02d", piastres / 100, piastres % 100);
    }
}
