public class Checkout {
    private static final long VAT_PERCENT = 14;

    private final PricingPolicy policy;

    public Checkout(PricingPolicy policy) {
        if (policy == null) {
            throw new IllegalArgumentException("pricing policy must not be null");
        }
        this.policy = policy;
    }

    public long discount(Order order) {
        return policy.discountFor(order);
    }

    // BR-08: VAT = 14% of (subtotal - discount), long arithmetic rounds down
    public long vat(Order order) {
        return vatOn(order.subtotal() - discount(order));
    }

    // BR-08: total = subtotal - discount + VAT (discount is calculated once)
    public long total(Order order) {
        long afterDiscount = order.subtotal() - discount(order);
        return afterDiscount + vatOn(afterDiscount);
    }

    private long vatOn(long afterDiscount) {
        return afterDiscount * VAT_PERCENT / 100;
    }

    public PricingPolicy getPolicy() {
        return policy;
    }
}
