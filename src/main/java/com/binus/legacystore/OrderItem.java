package com.binus.legacystore;

public class OrderItem {

    public int productId;
    public String productName;
    public int quantity;
    public double unitPrice;
    public double subtotal;

    public double itemDiscount;
    public String notes;

    public OrderItem() {
    }

    public OrderItem(int productId, String productName, int quantity, double unitPrice) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subtotal = quantity * unitPrice;
    }
}
