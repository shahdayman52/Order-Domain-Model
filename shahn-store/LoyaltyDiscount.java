public class LoyaltyDiscount implements PricingPolicy {
    private static final long DISCOUNT_PERCENT = 10;
    private static final long MAX_DISCOUNT = 10_000;

    @Override
    public long discountFor(Order order) {
        if (!order.getCustomer().isLoyaltyMember()) {
            return 0;
        }

        long subtotal = order.subtotal();
        if (subtotal >= MAX_DISCOUNT * 100 / DISCOUNT_PERCENT) {
            return MAX_DISCOUNT;
        }
        return subtotal * DISCOUNT_PERCENT / 100;
    }
}
