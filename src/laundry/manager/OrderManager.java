package laundry.manager;

import laundry.model.*;
import java.util.*;

public class OrderManager {

    private List<Order> orders = new ArrayList<>();

    // Tambah pesanan baru
    public void addOrder(Order order) {
        orders.add(order);
    }

    // Ambil semua pesanan
    public List<Order> getAllOrders() {
        return Collections.unmodifiableList(orders);
    }

    // Cari pesanan berdasarkan ID
    public Order getOrderById(int orderId) {
        for (Order o : orders) {
            if (o.getOrderId() == orderId) {
                return o;
            }
        }
        return null;
    }

    // Update status pesanan (PENDING, PROCESSING, COMPLETED)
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

    // Filter berdasarkan status pesanan
    public List<Order> getOrdersByStatus(OrderStatus status) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getStatus() == status) {
                result.add(o);
            }
        }
        return result;
    }

    // ===========================
    //      FITUR PEMBAYARAN
    // ===========================
    
    // Set pesanan menjadi dibayar
    public boolean payOrder(int orderId) {
        Order order = getOrderById(orderId);
        if (order != null && order.getPaymentStatus() == PaymentStatus.UNPAID) {
            order.setPaymentStatus(PaymentStatus.PAID);
            return true;
        }
        return false;
    }

    // Ambil semua pesanan yang belum dibayar
    public List<Order> getUnpaidOrders() {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getPaymentStatus() == PaymentStatus.UNPAID) {
                result.add(o);
            }
        }
        return result;
    }

    // Ambil semua pesanan yang sudah dibayar
    public List<Order> getPaidOrders() {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getPaymentStatus() == PaymentStatus.PAID) {
                result.add(o);
            }
        }
        return result;
    }

    public Order findOrderById(int id) {
        return orders.stream()
                .filter(o -> o.getOrderId() == id)
                .findFirst()
                .orElse(null);
    }
}
