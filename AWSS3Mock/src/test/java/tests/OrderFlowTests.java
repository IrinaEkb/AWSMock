package tests;

import org.testng.annotations.Test;
import services.OrderService;
import lambda.OrderLambdaHandler;
import events.OrderEvent;

/*
 Tests end-to-end order flow simulation.
*/

public class OrderFlowTests {

    @Test
    public void testOrderFlow() {

        System.out.println("Step 1: Initializing OrderService...");
        OrderService service = new OrderService();

        System.out.println("Step 2: Creating order with ID 'ORD-1', product 'apple', quantity 2...");
        OrderEvent event = service.createOrder("ORD-1", "apple", 2);

        System.out.println("Step 3: Sending order event to OrderLambdaHandler...");
        new OrderLambdaHandler().handle(event);

        System.out.println("Step 4: Order flow simulation completed.");
    }
}