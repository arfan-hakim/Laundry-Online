package laundry.ui;

import java.util.Scanner;

public class MainMenu {

    public void show() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== LAUNDRY MANAGEMENT SYSTEM ===");
            System.out.println("1. Customer Menu");
            System.out.println("2. Employee Menu");
            System.out.println("0. Exit");
            System.out.print("Pilih: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    new CustomerMenu().show();
                    break;
                case 2:
                    new EmployeeMenu().show();
                    break;
                case 0:
                    System.out.println("Keluar...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (choice != 0);
    }
}
