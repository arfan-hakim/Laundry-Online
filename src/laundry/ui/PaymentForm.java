package laundry.ui;

import java.util.Scanner;
import laundry.manager.OrderManager;
import laundry.model.Order;
import laundry.model.PaymentStatus;
import laundry.service.CashPayment;
import laundry.service.QrisPayment;
import laundry.service.PaymentMethod;

public class PaymentForm {

    private Scanner sc = new Scanner(System.in);
    private OrderManager orderManager;

    public PaymentForm(OrderManager om) {
        this.orderManager = om;
    }

    public void show() {
        System.out.println("\n=== FORM PEMBAYARAN ===");

        System.out.print("Masukkan ID Pesanan: ");
        int id = sc.nextInt();
        sc.nextLine();

        Order order = orderManager.findOrderById(id);

        if (order == null) {
            System.out.println("Pesanan tidak ditemukan!");
            return;
        }

        System.out.println("Total pembayaran: Rp " + order.getTotal());
        System.out.println("Status saat ini: " + order.getPaymentStatus());

        if (order.getPaymentStatus() == PaymentStatus.PAID) {
            System.out.println("Pesanan ini sudah dibayar!");
            return;
        }

        // ===== TAMPILKAN PILIHAN METODE =====
        System.out.println("\nPilih Metode Pembayaran:");
        System.out.println("1. Cash");
        System.out.println("2. QRIS");
        System.out.print("Pilih: ");
        int metode = sc.nextInt();
        sc.nextLine();

        PaymentMethod paymentMethod = null;

        switch (metode) {
            case 1:
                paymentMethod = new CashPayment();
                break;

            case 2:
                paymentMethod = new QrisPayment();
                break;

            default:
                System.out.println("Metode tidak valid!");
                return;
        }

        // ===== PROSES PEMBAYARAN =====
        boolean success = paymentMethod.processPayment(order);

        if (success) {
            order.setPaymentStatus(PaymentStatus.PAID);
            System.out.println("Pembayaran berhasil!");
        } else {
            System.out.println("Pembayaran gagal.");
        }
    }
}
