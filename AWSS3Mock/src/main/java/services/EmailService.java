package services;

/*
 Simulates email sending service.
 In real system this could be SES, SendGrid, etc.
*/

public class EmailService {

    public void sendOrderConfirmation(String orderId) {

        System.out.println("Email sent for order " + orderId);
    }
}