package services;

import events.PaymentEvent;

/*
 Simulates payment processing logic.
*/

public class PaymentService {

    public PaymentEvent processPayment(String orderId, double amount) {
        System.out.println("Payment processed for order " + orderId);
        return new PaymentEvent(orderId, amount, true);
    }
}