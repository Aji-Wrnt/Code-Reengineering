package com.binus.legacystore;

public class EmailService {

    private String smtpHost = "smtp.legacystore.com";
    private int smtpPort = 587;
    private String fromAddress = "noreply@legacystore.com";

    public void sendEmail(String to, String subject, String body) {
        System.out.println("[EMAIL] Connecting to " + smtpHost + ":" + smtpPort);
        System.out.println("[EMAIL] From: " + fromAddress);
        System.out.println("[EMAIL] To: " + to);
        System.out.println("[EMAIL] Subject: " + subject);
        System.out.println("[EMAIL] Body: " + body);
        System.out.println("[EMAIL] Sent.");
    }

    public void sendOrderConfirmation(Customer customer, Order order) {
        String subject = "Order Confirmation #" + order.orderId;

        StringBuilder body = new StringBuilder();
        body.append("Dear ").append(customer.name).append(",\n\n");
        body.append("Thank you for your order!\n\n");
        body.append("Order #: ").append(order.orderId).append("\n");
        body.append("Date: ").append(order.orderDate).append("\n");
        if (customer.customerType == 3) {
            body.append("VIP Customer - Thank you for your loyalty!\n");
        } else if (customer.customerType == 2) {
            body.append("Member Customer - Enjoy your 5% discount!\n");
        }
        body.append("\nItems:\n");
        for (OrderItem item : order.items) {
            body.append("  - ").append(item.productName);
            body.append(" x ").append(item.quantity);
            body.append(" @ Rp ").append(item.unitPrice);
            body.append(" = Rp ").append(item.subtotal).append("\n");
        }
        body.append("\n");
        body.append("Subtotal: Rp ").append(order.subtotal).append("\n");
        body.append("Discount: Rp ").append(order.discount).append("\n");
        body.append("Shipping: Rp ").append(order.shipping).append("\n");
        body.append("Tax: Rp ").append(order.tax).append("\n");
        body.append("TOTAL: Rp ").append(order.total).append("\n\n");
        body.append("Payment Method: ").append(order.paymentType).append("\n");
        body.append("Shipping Method: ").append(order.shippingMethod).append("\n");
        body.append("Shipping To:\n");
        body.append("  ").append(customer.street).append("\n");
        body.append("  ").append(customer.city).append(", ").append(customer.postalCode).append("\n");
        body.append("  ").append(customer.country).append("\n");
        if (order.isGift) {
            body.append("\nGift Message: ").append(order.giftMessage).append("\n");
        }
        body.append("\nBest regards,\nLegacy Store Team");

        sendEmail(customer.email, subject, body.toString());
    }

    public void sendShipmentNotification(Customer customer, Order order) {
        String subject = "Your Order #" + order.orderId + " Has Shipped";
        StringBuilder body = new StringBuilder();
        body.append("Dear ").append(customer.name).append(",\n\n");
        body.append("Your order has shipped!\n\n");
        body.append("Order #: ").append(order.orderId).append("\n");
        body.append("Tracking Number: ").append(order.trackingNumber).append("\n");
        body.append("Shipping Method: ").append(order.shippingMethod).append("\n\n");
        body.append("Best regards,\nLegacy Store Team");
        sendEmail(customer.email, subject, body.toString());
    }
}
