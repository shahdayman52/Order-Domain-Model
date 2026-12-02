// Stretch: EGP 50 off orders above EGP 1,000
public class RamadanDiscount implements PricingPolicy {
    private static final long MIN_SUBTOTAL = 100_000; // EGP 1,000.00
    private static final long DISCOUNT = 5_000;       // EGP 50.00

    @Override
    public long discountFor(Order order) {
        if (order.subtotal() > MIN_SUBTOTAL) {
            return DISCOUNT;
        }
        return 0L;
    }
}
