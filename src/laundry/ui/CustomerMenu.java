package laundry.ui;

import java.util.Scanner;
import laundry.manager.OrderManager;
import laundry.manager.IDGenerator;
import laundry.model.Customer;
import laundry.model.Order;

public class CustomerMenu {

    private Scanner sc = new Scanner(System.in);
    private OrderManager orderManager = new OrderManager();

    public void show() {
        int choice;

        do {
            System.out.println("\n=== CUSTOMER MENU ===");
            System.out.println("1. Buat Pesanan Baru");
            System.out.println("2. Lihat Daftar Pesanan");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    new NewOrderForm(orderManager).show();
                    break;
                case 2:
                    new OrderListForm(orderManager).show();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (choice != 0);
    }
}
