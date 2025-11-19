package laundry.service;

import laundry.model.Order;

public class CashPayment implements PaymentMethod {

    @Override
    public boolean processPayment(Order order) {
        System.out.println("Pembayaran cash diterima.");
        return true;
    }
}
