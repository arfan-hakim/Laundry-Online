package laundry.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private Customer customer;
    private boolean isMember;
    private List<OrderItem> items;
    private String date;
    private OrderStatus status;
    private PaymentStatus paymentStatus = PaymentStatus.UNPAID;

    public Order(int orderId, Customer customer, boolean isMember, String date) {
        this.orderId = orderId;
        this.customer = customer;
        this.isMember = isMember;
        this.date = date;
        this.status = OrderStatus.PENDING;
        this.items = new ArrayList<>();
    }

    public Order(int orderId, Customer cust, String today) {
    this.orderId = orderId;
    this.customer = cust;
    this.date = today;
    this.isMember = false;
    this.status = OrderStatus.PENDING;
    this.items = new ArrayList<>(); 
}


    public void addItem(LaundryItem item, int quantity) {
        items.add(new OrderItem(item, quantity));
    }
    
    public void addItem(Satuan satuan) {
    this.items.add(new OrderItem(satuan, satuan.getQuantity()));
}
    
     public void addItem(Kiloan kiloan) {
    this.items.add(new OrderItem(kiloan, 1));
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotalPrice() {
        double total = 0;

        for (OrderItem oi : items) {
            total += oi.getSubtotal();
        }

        // Diskon otomatis jika member
        if (isMember) {
            total *= 0.90; // diskon 10%
        }

        return total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order #" + orderId +
                "\nCustomer: " + customer.getName() +
                "\nStatus: " + status +
                "\nTotal Harga: " + getTotalPrice();
    }

    public boolean isMember() {
        return isMember;
    }

    public int getOrderId() {
        return orderId;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
}

    public void setPaymentStatus(PaymentStatus status) {
        this.paymentStatus = status;
}

    public double getTotal() {
    double total = 0;

    for (OrderItem item : items) {
        total += item.getSubtotal();
    }

    return total;
}

}

