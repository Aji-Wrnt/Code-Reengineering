package com.binus.legacystore;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {

    public int orderId;
    public int customerId;
    public Date orderDate;

    public List<OrderItem> items = new ArrayList<>();

    public double subtotal;
    public double discount;
    public double shipping;
    public double tax;
    public double total;

    public String paymentType;
    public String shippingMethod;
    public String status;

    public boolean isGift;
    public String giftMessage;
    public String giftWrapType;

    public String trackingNumber;
    public Date shippedDate;
    public Date deliveredDate;

    public String couponCode;

    public String salesPersonId;
    public String internalNotes;

    public Order() {
        this.orderDate = new Date();
        this.status = "PENDING";
    }
}
