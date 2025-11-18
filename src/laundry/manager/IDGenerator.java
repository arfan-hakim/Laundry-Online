package laundry.manager;

public class IDGenerator {

    private static int customerCounter = 1;
    private static int employeeCounter = 1;
    private static int orderCounter = 1;

    // ID untuk Customer
    public static String generateCustomerId() {
        return String.format("CUST%03d", customerCounter++);
    }

    // ID untuk Employee
    public static String generateEmployeeId() {
        return String.format("EMP%03d", employeeCounter++);
    }

    // ID untuk Order (int karena Order membutuhkan int ID)
    public static int generateOrderId() {
        return orderCounter++;
    }
}
