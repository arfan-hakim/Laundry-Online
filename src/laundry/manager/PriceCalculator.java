package laundry.manager;

import laundry.model.*;

public class PriceCalculator {

    private static final double MEMBER_DISCOUNT = 0.10;

    // Hitung subtotal untuk OrderItem
    public static double calculateItemSubtotal(OrderItem item) {
        return item.getSubtotal();
    }

    // Hitung total harga order (dengan diskon)
    public static double calculateOrderTotal(Order order) {
        double total = 0;

        for (OrderItem item : order.getItems()) {
            total += calculateItemSubtotal(item);
        }

        // Diskon member
        if (order.isMember()) {
            total = total - (total * MEMBER_DISCOUNT);
        }

        return total;
    }
}
