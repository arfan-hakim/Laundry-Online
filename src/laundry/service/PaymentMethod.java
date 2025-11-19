package laundry.service;

import laundry.model.Order;

public interface PaymentMethod {
    boolean processPayment(Order order);
}
