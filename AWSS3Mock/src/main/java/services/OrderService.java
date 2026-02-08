package services;

import events.OrderEvent;

/*
 Business logic for order placement.
 Normally would save order to DB and publish event.
*/

public class OrderService {

    public OrderEvent createOrder(String orderId, String product, int qty) {
        System.out.println("Order created " + orderId);
        return new OrderEvent(orderId, product, qty);
    }
}