package lambda;

import events.PaymentEvent;

/*
 Simulates Lambda triggered after payment success.
*/

public class PaymentLambdaHandler {

    public void handle(PaymentEvent event) {
        if (event.success) {
            System.out.println("Order status updated for " + event.orderId);
            System.out.println("Invoice generated");
            System.out.println("Warehouse notified");
        }
    }
}