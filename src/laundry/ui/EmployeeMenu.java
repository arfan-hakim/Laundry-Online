package laundry.ui;

import laundry.manager.OrderManager;
import java.util.Scanner;

public class EmployeeMenu {

    private Scanner sc = new Scanner(System.in);
    private OrderManager orderManager = new OrderManager();

    public void show() {
        int choice;

        do {
            System.out.println("\n=== EMPLOYEE MENU ===");
            System.out.println("1. Update Status Pesanan");
            System.out.println("2. Lihat Semua Pesanan");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    new UpdateStatusForm(orderManager).show();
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
