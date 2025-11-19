package laundry.manager;

public class IDGenerator {

    private static int orderCounter = 1;

    // ID untuk Order (int karena Order membutuhkan int ID)
    public static int generateOrderId() {
        return orderCounter++;
    }
}