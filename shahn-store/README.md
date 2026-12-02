# Shahn Store Order Domain

## Build and run

Requires JDK 21 or newer. From the `shahn-store` folder:

```
javac *.java
java Main
```

## Rule map

Rule map: each business rule and the class and method that enforces it.

- BR-01: `Product` constructor (validates SKU and unit price; fields are `private final`, getters only)
- BR-02: `Customer` constructor (validates the phone number: 11 digits, starts with 010, 011, 012 or 015)
- BR-03: `OrderLine` constructor (quantity 1 to 10) and `OrderLine.lineTotal()`
- BR-04: `Order` constructor, `Order.addLine()` (at most 5 lines) and `Order.subtotal()`
- BR-05: `Order.addLine()`, `Order.pay()`, `Order.ship()` and `Order.cancel()` (status flow NEW → PAID → SHIPPED, cancel only from NEW or PAID)
- BR-06: `LoyaltyDiscount.discountFor()` (10% of the subtotal, capped at 10_000 piastres)
- BR-07: `BulkDiscount.discountFor()` (5% of the subtotal for 5 units or more)
- BR-08: `Checkout.vat()` and `Checkout.total()` (14% VAT on subtotal minus discount, rounded down)

## Stretch

Run the stretch demo with `java StretchDemo` (after `javac *.java`). It also runs the Step 1 product check (a valid product printed through getters, and a product priced 0 rejected).

- Third policy: `RamadanDiscount.discountFor()` (EGP 50 off orders above EGP 1,000), used through the same `Checkout` with no changes to `Checkout` or the loop
- Same SKU: `Order.addLine()` merges a second line with the same SKU into the existing line by increasing its quantity (the merged quantity must still be 1 to 10)
