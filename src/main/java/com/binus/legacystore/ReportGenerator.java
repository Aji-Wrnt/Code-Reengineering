package com.binus.legacystore;

import java.util.List;

public class ReportGenerator {

    public String generateSalesReport(List<Order> orders, List<Customer> customers) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("              SALES REPORT                          \n");
        sb.append("====================================================\n");
        sb.append("Generated: ").append(new java.util.Date()).append("\n\n");

        double totalSales = 0;
        double totalDiscount = 0;
        double totalTax = 0;
        double totalShipping = 0;
        int orderCount = 0;

        for (Order o : orders) {
            if (!o.status.equals("CANCELLED")) {
                totalSales += o.total;
                totalDiscount += o.discount;
                totalTax += o.tax;
                totalShipping += o.shipping;
                orderCount++;
            }
        }

        sb.append("Total Orders: ").append(orderCount).append("\n");
        sb.append("Total Sales: Rp ").append(totalSales).append("\n");
        sb.append("Total Discount: Rp ").append(totalDiscount).append("\n");
        sb.append("Total Tax: Rp ").append(totalTax).append("\n");
        sb.append("Total Shipping: Rp ").append(totalShipping).append("\n");
        sb.append("Average Order Value: Rp ");
        if (orderCount > 0) {
            sb.append(totalSales / orderCount);
        } else {
            sb.append("0");
        }
        sb.append("\n\n");

        sb.append("Order Details:\n");
        sb.append("----------------------------------------------------\n");
        for (Order o : orders) {
            sb.append("Order #").append(o.orderId);
            sb.append(" - ").append(o.status);
            sb.append(" - Rp ").append(o.total);
            sb.append("\n");
        }
        sb.append("====================================================\n");
        return sb.toString();
    }

    public String generateCustomerReport(List<Customer> customers, List<Order> orders) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("            CUSTOMER REPORT                         \n");
        sb.append("====================================================\n");
        sb.append("Generated: ").append(new java.util.Date()).append("\n\n");

        int totalCustomers = customers.size();
        int activeCustomers = 0;
        int regularCount = 0;
        int memberCount = 0;
        int vipCount = 0;
        int corporateCount = 0;

        for (Customer c : customers) {
            if (c.isActive) activeCustomers++;
            if (c.customerType == 1) regularCount++;
            else if (c.customerType == 2) memberCount++;
            else if (c.customerType == 3) vipCount++;
            else if (c.customerType == 4) corporateCount++;
        }

        sb.append("Total Customers: ").append(totalCustomers).append("\n");
        sb.append("Active Customers: ").append(activeCustomers).append("\n");
        sb.append("  Regular: ").append(regularCount).append("\n");
        sb.append("  Member: ").append(memberCount).append("\n");
        sb.append("  VIP: ").append(vipCount).append("\n");
        sb.append("  Corporate: ").append(corporateCount).append("\n\n");

        sb.append("Customer List:\n");
        sb.append("----------------------------------------------------\n");
        for (Customer c : customers) {
            sb.append(c.id).append(" - ").append(c.name);
            sb.append(" (").append(c.getCustomerTypeLabel()).append(")");
            sb.append(" - Spent: Rp ").append(c.totalSpent);
            sb.append("\n");
        }
        sb.append("====================================================\n");
        return sb.toString();
    }

    public String generateInventoryReport(List<Product> products) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("            INVENTORY REPORT                        \n");
        sb.append("====================================================\n");
        sb.append("Generated: ").append(new java.util.Date()).append("\n\n");

        int totalProducts = products.size();
        int outOfStockCount = 0;
        int lowStockCount = 0;
        double totalInventoryValue = 0;

        for (Product p : products) {
            if (p.stockQuantity == 0) outOfStockCount++;
            else if (p.stockQuantity < 10) lowStockCount++;
            totalInventoryValue += p.price * p.stockQuantity;
        }

        sb.append("Total Products: ").append(totalProducts).append("\n");
        sb.append("Out of Stock: ").append(outOfStockCount).append("\n");
        sb.append("Low Stock (<10): ").append(lowStockCount).append("\n");
        sb.append("Total Inventory Value: Rp ").append(totalInventoryValue).append("\n\n");

        sb.append("Product List:\n");
        sb.append("----------------------------------------------------\n");
        for (Product p : products) {
            sb.append(p.productId).append(" - ").append(p.name);
            sb.append(" (").append(p.getCategoryLabel()).append(")");
            sb.append(" - Stock: ").append(p.stockQuantity);
            sb.append(" - Price: Rp ").append(p.price);
            sb.append("\n");
        }
        sb.append("====================================================\n");
        return sb.toString();
    }
}
