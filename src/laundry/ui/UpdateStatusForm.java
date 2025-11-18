package laundry.ui;

import laundry.manager.OrderManager;
import laundry.model.Order;
import laundry.model.OrderStatus;

import java.util.Scanner;

public class UpdateStatusForm {

    private OrderManager orderManager;
    private Scanner sc = new Scanner(System.in);

    public UpdateStatusForm(OrderManager m) {
        this.orderManager = m;
    }

    public void show() {
        System.out.println("\n=== UPDATE STATUS PESANAN ===");

        System.out.print("Masukkan Order ID: ");
        int id = sc.nextInt();

        Order o = orderManager.getOrderById(id);

        if (o == null) {
            System.out.println("Order tidak ditemukan.");
            return;
        }

        System.out.println("Status Saat Ini: " + o.getStatus());
        System.out.println("Pilih Status Baru:");
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println("- " + status);
        }

        System.out.print("Masukkan status baru: ");
        String st = sc.next().toUpperCase();

        try {
            OrderStatus newStatus = OrderStatus.valueOf(st);
            o.setStatus(newStatus);
            System.out.println("Status berhasil diupdate!");
        } catch (Exception e) {
            System.out.println("Status tidak valid!");
        }
    }
}
