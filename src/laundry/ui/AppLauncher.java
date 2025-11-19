package laundry.ui;

import laundry.manager.OrderManager;

public class AppLauncher {
    public static void main(String[] args) {

        OrderManager manager = new OrderManager();
        MainMenu menu = new MainMenu(manager);
        menu.show();
    }
}
