package com.binus.legacystore;

import java.util.Map;

public record CreateOrderRequest(
    int customerId,
    Map<Integer, Integer> productQuantities,
    String paymentType,
    String shippingMethod,
    String couponCode,
    boolean isGift,
    String giftMessage
) {
}
