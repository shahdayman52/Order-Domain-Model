public class BulkDiscount implements PricingPolicy {

    @Override
    public long discountFor(Order order) {
        return 0;
    }
}
