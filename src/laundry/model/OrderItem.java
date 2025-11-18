package laundry.model;

public class OrderItem {
    private LaundryItem item;
    private int quantity;
    private double subtotal;

    public OrderItem(LaundryItem item, int quantity) {

        // Jika item kiloan, quantity harus selalu 1 (karena berat sudah dihitung)
        if (item instanceof Kiloan) {
            this.quantity = 1;
        } else {
            this.quantity = quantity;
        }

        this.item = item;
        this.subtotal = item.calculatePrice() * this.quantity;
    }

    public LaundryItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return subtotal;
    }

    @Override
    public String toString() {
        return item.getName() +
                " x " + quantity +
                " = " + subtotal;
    }
}
