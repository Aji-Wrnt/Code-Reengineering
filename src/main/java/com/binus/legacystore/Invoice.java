package com.binus.legacystore;

public class Invoice {

    public String generateInvoice(Order order, Customer customer) {
        StringBuilder sb = new StringBuilder();

        sb.append("====================================================\n");
        sb.append("                LEGACY STORE                       \n");
        sb.append("         Jl. Kemanggisan Ilir III No. 45            \n");
        sb.append("              Jakarta Barat 11480                   \n");
        sb.append("           Phone: (021) 1234-5678                   \n");
        sb.append("           NPWP: 01.234.567.8-901.000               \n");
        sb.append("====================================================\n");
        sb.append("                   INVOICE                          \n");
        sb.append("====================================================\n");

        sb.append("Invoice #: INV-").append(order.orderId).append("\n");
        sb.append("Date: ").append(order.orderDate).append("\n");
        sb.append("\n");
        sb.append("Bill To:\n");
        sb.append("  ").append(customer.name).append("\n");
        sb.append("  ").append(customer.email).append("\n");
        sb.append("  ").append(customer.phoneNumber).append("\n");
        sb.append("\n");
        sb.append("Shipping Address:\n");
        sb.append("  ").append(customer.street).append("\n");
        sb.append("  ").append(customer.city).append(", ").append(customer.postalCode).append("\n");
        sb.append("  ").append(customer.country).append("\n");
        sb.append("----------------------------------------------------\n");

        if (customer.customerType == 3) {
            sb.append(">>> VIP CUSTOMER <<<\n");
        } else if (customer.customerType == 2) {
            sb.append(">>> MEMBER <<<\n");
        } else if (customer.customerType == 4) {
            sb.append(">>> CORPORATE CUSTOMER <<<\n");
            if (customer.taxId != null) {
                sb.append("Tax ID: ").append(customer.taxId).append("\n");
            }
        }

        sb.append("\n");
        sb.append(String.format("%-30s %5s %12s %12s\n", "Item", "Qty", "Unit Price", "Subtotal"));
        sb.append("----------------------------------------------------\n");
        for (OrderItem item : order.items) {
            String name = item.productName;
            if (name.length() > 28) {
                name = name.substring(0, 28);
            }
            sb.append(String.format("%-30s %5d %12.2f %12.2f\n",
                name, item.quantity, item.unitPrice, item.subtotal));
        }
        sb.append("----------------------------------------------------\n");

        sb.append(String.format("%-49s %12.2f\n", "Subtotal:", order.subtotal));
        if (order.discount > 0) {
            sb.append(String.format("%-49s %12.2f\n", "Discount:", -order.discount));
        }
        sb.append(String.format("%-49s %12.2f\n", "Shipping:", order.shipping));
        sb.append(String.format("%-49s %12.2f\n", "Tax (11%):", order.tax));
        sb.append("====================================================\n");
        sb.append(String.format("%-49s %12.2f\n", "TOTAL (IDR):", order.total));
        sb.append("====================================================\n");

        sb.append("Payment Method: ").append(order.paymentType).append("\n");
        sb.append("Shipping Method: ").append(order.shippingMethod).append("\n");
        sb.append("Status: ").append(order.status).append("\n");

        if (order.isGift) {
            sb.append("\n*** GIFT ORDER ***\n");
            sb.append("Gift Message: ").append(order.giftMessage).append("\n");
        }

        sb.append("\n");
        sb.append("Thank you for your business!\n");
        sb.append("====================================================\n");

        return sb.toString();
    }

    public String generateReceipt(Order order, Customer customer) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("                LEGACY STORE                       \n");
        sb.append("         Jl. Kemanggisan Ilir III No. 45            \n");
        sb.append("              Jakarta Barat 11480                   \n");
        sb.append("====================================================\n");
        sb.append("                  RECEIPT                          \n");
        sb.append("====================================================\n");
        sb.append("Receipt #: RCP-").append(order.orderId).append("\n");
        sb.append("Date: ").append(order.orderDate).append("\n");
        sb.append("Customer: ").append(customer.name).append("\n");
        sb.append("----------------------------------------------------\n");
        for (OrderItem item : order.items) {
            sb.append(item.productName)
              .append(" x").append(item.quantity)
              .append(" = Rp ").append(item.subtotal).append("\n");
        }
        sb.append("----------------------------------------------------\n");
        sb.append("TOTAL: Rp ").append(order.total).append("\n");
        sb.append("Payment: ").append(order.paymentType).append("\n");
        sb.append("====================================================\n");
        sb.append("Thank you!\n");
        return sb.toString();
    }
}
