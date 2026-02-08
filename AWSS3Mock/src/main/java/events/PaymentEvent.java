package events;

/*
 Represents payment event payload after successful payment transaction.
*/

public class PaymentEvent {

    public String orderId;
    public double amount;
    public boolean success;

    public PaymentEvent(String orderId, double amount, boolean success) {
        this.orderId = orderId;
        this.amount = amount;
        this.success = success;
    }
}