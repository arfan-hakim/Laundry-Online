package laundry.service;

import laundry.model.Order;

public class QrisPayment implements PaymentMethod {

    @Override
    public boolean processPayment(Order order) {
        System.out.println("QRIS berhasil dipindai.");
        return true;
    }
}
