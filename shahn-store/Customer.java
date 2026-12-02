// BR-02: a customer always has a valid Egyptian mobile number
public class Customer {
    private final String id;
    private final String name;
    private final String phone; // String, not a number, so the leading 0 is kept
    private final boolean loyaltyMember;

    public Customer(String id, String name, String phone, boolean loyaltyMember) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Customer ID must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name must not be blank");
        }
        // 11 digits: starts with 01, third digit is 0, 1, 2 or 5, then 8 more digits
        if (phone == null || !phone.matches("01[0125]\\d{8}")) {
            throw new IllegalArgumentException("Invalid phone number: " + phone);
        }
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.loyaltyMember = loyaltyMember;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isLoyaltyMember() {
        return loyaltyMember;
    }
}
