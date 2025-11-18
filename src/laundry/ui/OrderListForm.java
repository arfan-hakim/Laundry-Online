package laundry.ui;

import laundry.manager.OrderManager;
import laundry.model.Order;

import java.util.List;

public class OrderListForm {

    private OrderManager orderManager;

    public OrderListForm(OrderManager m) {
        this.orderManager = m;
    }

    public void show() {
        System.out.println("\n=== DAFTAR SEMUA PESANAN ===");

        List<Order> list = orderManager.getAllOrders();

        if (list.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        for (Order o : list) {
            System.out.println("---------------------------------");
            System.out.println(o);
        }
    }
}
