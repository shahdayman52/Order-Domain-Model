public class BulkDiscount implements PricingPolicy {
    private static final int MIN_UNITS = 5;
    private static final long DISCOUNT_PERCENT = 5;

    @Override
    public long discountFor(Order order) {
        if (order.totalUnits() >= MIN_UNITS) {
            return order.subtotal() * DISCOUNT_PERCENT / 100;
        }

        return 0L;
    }
}
