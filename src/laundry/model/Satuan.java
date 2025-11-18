package laundry.model;

public class Satuan extends LaundryItem {
    private int quantity;
    private double pricePerItem;

    public Satuan(String name, int quantity, double pricePerItem) {
        super(name);
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerItem() {
        return pricePerItem;
    }

    @Override
    public double calculatePrice() {
        return quantity * pricePerItem;
    }
}
