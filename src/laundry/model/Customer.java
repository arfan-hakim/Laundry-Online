package laundry.model;

public class Customer extends User {
    private String address;

    public Customer(String id, String name, String phone, String address) {
        super(id, name, phone);
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
