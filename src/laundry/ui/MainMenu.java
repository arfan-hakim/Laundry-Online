package laundry.ui;

import java.util.Scanner;
import laundry.manager.OrderManager;

public class MainMenu {

    private final Scanner sc = new Scanner(System.in);
    private final OrderManager orderManager;

    public MainMenu(OrderManager manager) {
        this.orderManager = manager;
    }

    public void show() {
        int pilih;

        do {
            System.out.println("\n=== LAUNDRY MANAGEMENT SYSTEM ===");
            System.out.println("1. Buat Pesanan Baru");
            System.out.println("2. Lihat Daftar Pesanan");
            System.out.println("3. Update Status Pesanan");
            System.out.println("4. Pembayaran");
            System.out.println("0. Exit");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1 -> {
                    NewOrderForm form = new NewOrderForm(orderManager);
                    form.show();
                }

                case 2 -> {
                    OrderListForm listForm = new OrderListForm(orderManager);
                    listForm.show();
                }

                case 3 -> {
                    UpdateStatusForm updateForm = new UpdateStatusForm(orderManager);
                    updateForm.show();
                }
                
                case 4 -> new PaymentForm(orderManager).show();

                case 0 -> System.out.println("Keluar...");

                default -> System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 0);
    }
}
