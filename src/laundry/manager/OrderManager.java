package laundry.manager;

import laundry.model.*;
import java.util.*;

public class OrderManager {

    private List<Order> orders = new ArrayList<>();

    // Tambah pesanan baru
    public void addOrder(Order order) {
        orders.add(order);
    }

    // Ambil semua pesanan (read-only, aman untuk GUI)
    public List<Order> getAllOrders() {
        return Collections.unmodifiableList(orders);
    }

    // Cari pesanan berdasarkan ID
    public Order getOrderById(int orderId) {
        for (Order o : orders) {
            if (o.getOrderId() == orderId) {   // getOrderId harus ada di Order.java
                return o;
            }
        }
        return null;
    }

    // Update status pesanan
    public boolean updateStatus(int orderId, OrderStatus newStatus) {
        Order order = getOrderById(orderId);
        if (order != null) {
            order.setStatus(newStatus);
            return true;
        }
        return false;
    }

    // Hapus pesanan
    public boolean removeOrder(int orderId) {
        Order order = getOrderById(orderId);
        if (order != null) {
            return orders.remove(order);
        }
        return false;
    }

    // OPTIONAL: Cari order berdasarkan status (berguna di GUI)
    public List<Order> getOrdersByStatus(OrderStatus status) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getStatus() == status) {
                result.add(o);
            }
        }
        return result;
    }
}
