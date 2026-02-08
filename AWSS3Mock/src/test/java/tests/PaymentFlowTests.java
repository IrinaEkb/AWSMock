package tests;

import org.testng.annotations.Test;
import services.PaymentService;
import lambda.PaymentLambdaHandler;
import events.PaymentEvent;

/*
 Tests payment processing flow simulation.
*/

public class PaymentFlowTests {

    @Test
    public void testPaymentFlow() {
        PaymentService payment = new PaymentService();
        PaymentEvent event = payment.processPayment("ORD-1", 25.0);

        new PaymentLambdaHandler().handle(event);
    }
}