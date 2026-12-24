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
        String subject = "Order Confirmation #" + order.getOrderId();

        StringBuilder body = new StringBuilder();
        body.append("Dear ").append(customer.getName()).append(",\n\n");
        body.append("Thank you for your order!\n\n");
        body.append("Order #: ").append(order.getOrderId()).append("\n");
        body.append("Date: ").append(order.getOrderDate()).append("\n");
        if (customer.getCustomerType() == CustomerType.VIP) {
            body.append("VIP Customer - Thank you for your loyalty!\n");
        } else if (customer.getCustomerType() == CustomerType.MEMBER) {
            body.append("Member Customer - Enjoy your 5% discount!\n");
        }
        body.append("\nItems:\n");
        for (OrderItem item : order.getItems()) {
            body.append("  - ").append(item.getProductName());
            body.append(" x ").append(item.getQuantity());
            body.append(" @ Rp ").append(item.getUnitPrice());
            body.append(" = Rp ").append(item.getSubtotal()).append("\n");
        }
        body.append("\n");
        body.append("Subtotal: Rp ").append(order.getSubtotal()).append("\n");
        body.append("Discount: Rp ").append(order.getDiscount()).append("\n");
        body.append("Shipping: Rp ").append(order.getShipping()).append("\n");
        body.append("Tax: Rp ").append(order.getTax()).append("\n");
        body.append("TOTAL: Rp ").append(order.getTotal()).append("\n\n");
        body.append("Payment Method: ").append(order.getPaymentType()).append("\n");
        body.append("Shipping Method: ").append(order.getShippingMethod()).append("\n");
        body.append("Shipping To:\n");
        body.append("  ").append(customer.getStreet()).append("\n");
        body.append("  ").append(customer.getCity()).append(", ").append(customer.getPostalCode()).append("\n");
        body.append("  ").append(customer.getCountry()).append("\n");
        if (order.isGift()) {
            body.append("\nGift Message: ").append(order.getGiftMessage()).append("\n");
        }
        body.append("\nBest regards,\nLegacy Store Team");

        sendEmail(customer.getEmail(), subject, body.toString());
    }

    public void sendShipmentNotification(Customer customer, Order order) {
        String subject = "Your Order #" + order.getOrderId() + " Has Shipped";
        StringBuilder body = new StringBuilder();
        body.append("Dear ").append(customer.getName()).append(",\n\n");
        body.append("Your order has shipped!\n\n");
        body.append("Order #: ").append(order.getOrderId()).append("\n");
        body.append("Tracking Number: ").append(order.getTrackingNumber()).append("\n");
        body.append("Shipping Method: ").append(order.getShippingMethod()).append("\n\n");
        body.append("Best regards,\nLegacy Store Team");
        sendEmail(customer.getEmail(), subject, body.toString());
    }
}
