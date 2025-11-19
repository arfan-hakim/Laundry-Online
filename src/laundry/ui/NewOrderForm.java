package laundry.ui;

import java.util.Scanner;
import laundry.manager.OrderManager;
import laundry.manager.IDGenerator;
import laundry.model.*;

public class NewOrderForm {

    private Scanner sc = new Scanner(System.in);
    private OrderManager orderManager;

    public NewOrderForm(OrderManager manager) {
        this.orderManager = manager;
    }

    public void show() {
        System.out.println("\n=== FORM PESANAN BARU ===");

        System.out.print("Nama Customer: ");
        String name = sc.nextLine();
        System.out.print("ID Customer: ");
        String id = sc.nextLine();
        System.out.print("Nomor HP: ");
        String phone = sc.nextLine();
        System.out.print("Alamat: ");
        String address = sc.nextLine();

        Customer cust = new Customer(id, name, phone, address);

        int orderId;
        orderId = IDGenerator.generateOrderId();
        Order order = new Order(orderId, cust, "Today");

        int opt;
        do {
            System.out.println("\nTambah Item:");
            System.out.println("1. Laundry Kiloan");
            System.out.println("2. Laundry Satuan");
            System.out.println("0. Selesai");
            System.out.print("Pilih: ");
            opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {
                case 1:
                    System.out.print("Nama item: ");
                    String nk = sc.nextLine();
                    System.out.print("Berat (kg): ");
                    double w = sc.nextDouble();
                    order.addItem(new Kiloan(nk, w));
                    break;

                case 2:
                    System.out.print("Nama item: ");
                    String ns = sc.nextLine();
                    System.out.print("Jumlah: ");
                    int q = sc.nextInt();
                    System.out.print("Harga per item: ");
                    double h = sc.nextDouble();
                    order.addItem(new Satuan(ns, q, h));
                    break;
            }

        } while (opt != 0);

        orderManager.addOrder(order);
        System.out.println("Pesanan berhasil dibuat!");
    }
}
