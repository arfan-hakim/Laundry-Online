package laundry.model;

public abstract class LaundryItem {
    protected String name;

    public LaundryItem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePrice();
}
