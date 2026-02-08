package events;

/*
 Represents order event payload that would normally be sent to AWS Lambda via SQS/SNS/EventBridge.
*/

public class OrderEvent {

    public String orderId;
    public String product;
    public int quantity;

    public OrderEvent(String orderId, String product, int quantity) {
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
    }
}