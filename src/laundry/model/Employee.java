package laundry.model;

public class Employee extends User {
    private String role;

    public Employee(String id, String name, String phone, String role) {
        super(id, name, phone);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
