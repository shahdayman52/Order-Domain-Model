public class LoyaltyDiscount implements PricingPolicy {
    private static final long DISCOUNT_PERCENT = 10;
    private static final long MAX_DISCOUNT = 10_000;

    @Override
    public long discountFor(Order order) {
        if (!order.getCustomer().isLoyaltyMember()) {
            return 0;
        }

        // BR-06: 10% of the subtotal, capped at 10_000 piastres
        return Math.min(order.subtotal() * DISCOUNT_PERCENT / 100, MAX_DISCOUNT);
    }
}
