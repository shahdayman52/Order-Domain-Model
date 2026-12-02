/**
 * Step 1 check and stretch goals demo, kept apart from Main so Main's output
 * stays exactly the required block plus the three rule checks.
 * Run with: java StretchDemo
 */
public class StretchDemo {

    public static void main(String[] args) {
        Product cable = new Product("CBL-1M", "USB-C Cable", 15_000L);
        Product charger = new Product("CHG-20W", "USB-C Charger", 45_000L);
        Product powerBank = new Product("PWR-10K", "Power Bank", 80_000L);
        Customer aya = new Customer("C-001", "Aya", "01012345678", true);
        Customer omar = new Customer("C-002", "Omar", "01198765432", false);

        // Step 1 check: a valid product shows its data through getters only,
        // and an invalid one is refused by the constructor.
        System.out.println("Product: " + cable.getSku() + " | " + Main.egp(cable.getUnitPrice()));
        try {
            new Product("CBL-1M", "USB-C Cable", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid product: " + e.getMessage());
        }

        // Stretch 1: a third policy plugs into the same Checkout with no changes to it
        Order o4 = new Order("O-1004", aya);
        o4.addLine(powerBank, 2);
        o4.addLine(charger, 1);
        Checkout ramadan = new Checkout(new RamadanDiscount());
        System.out.println(o4.getOrderNumber() + " | " + ramadan.getPolicy().getClass().getSimpleName()
                + " | subtotal " + Main.egp(o4.subtotal())
                + " | discount " + Main.egp(ramadan.discount(o4))
                + " | VAT " + Main.egp(ramadan.vat(o4))
                + " | total " + Main.egp(ramadan.total(o4)));

        // Stretch 2: the same SKU twice merges into one line instead of adding a second one
        Order merged = new Order("O-1006", omar);
        merged.addLine(cable, 2);
        merged.addLine(cable, 3);
        System.out.println(merged.getOrderNumber() + " | CBL-1M x2 then x3 merged | units "
                + merged.totalUnits() + " | subtotal " + Main.egp(merged.subtotal()));
        try {
            merged.addLine(cable, 6);
        } catch (IllegalArgumentException e) {
            System.out.println("Merge refused: " + e.getMessage());
        }
    }
}
