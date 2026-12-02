// BR-01: a product is always valid and never changes after it is created
public class Product {
    private final String sku;
    private final String name;
    private final long unitPrice; // in piastres: 15_000 = EGP 150.00

    // Main constructor: all validation lives here
    public Product(String sku, String name, long unitPrice) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be blank");
        }
        if (unitPrice <= 0) {
            throw new IllegalArgumentException("Unit price must be above 0, got " + unitPrice);
        }
        this.sku = sku;
        this.name = name;
        this.unitPrice = unitPrice;
    }

    // Shortcut constructor: uses the SKU as the name and reuses the validation above via this(...)
    public Product(String sku, long unitPrice) {
        this(sku, sku, unitPrice);
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public long getUnitPrice() {
        return unitPrice;
    }
}
