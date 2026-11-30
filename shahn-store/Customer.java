// BR-02: a customer always has a valid Egyptian mobile number
public class Customer {
 private final String id;
 private final String name;
 private final String phone;// String, not a number, so the leading 0 is kept
 private final boolean loyaltyMember;

 public Customer(String id, String name, String phone, boolean loyaltyMember) {

    //regex start with 01 - 3rd number should be [0,1,2,5] then 8 digits
    if(phone == null || !phone.matches("01[0125]\\d{8}"))
        throw new IllegalArgumentException("Invalid Phone Number: " + phone);
    this.id = id;
    this.name = name;
    this.loyaltyMember = loyaltyMember;
    this.phone = phone;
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




