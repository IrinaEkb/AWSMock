package lambda;

import events.OrderEvent;
import services.EmailService;
import services.InventoryService;

/*
 Simulates AWS Lambda triggered after order placement event.
*/

public class OrderLambdaHandler {

    private final EmailService emailService = new EmailService();
    private final InventoryService inventoryService = new InventoryService();

    public void handle(OrderEvent event) {
        inventoryService.reduceStock(event.product, event.quantity);
        emailService.sendOrderConfirmation(event.orderId);
        System.out.println("Order Lambda processed " + event.orderId);
    }
}