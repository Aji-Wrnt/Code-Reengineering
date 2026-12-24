package com.binus.legacystore;

public class ShippingCalculator {

    public double calculateShipping(String method, double totalWeight) {
        return calculateShipping(ShippingMethod.fromString(method), totalWeight);
    }

    public double calculateShipping(ShippingMethod method, double totalWeight) {
        double cost = 0;
        if (method == ShippingMethod.REGULAR) {
            cost = totalWeight * SystemConstants.SHIPPING_REGULAR_RATE_PER_KG;
            if (cost < SystemConstants.SHIPPING_REGULAR_MIN_COST) cost = SystemConstants.SHIPPING_REGULAR_MIN_COST;
        } else if (method == ShippingMethod.EXPRESS) {
            cost = totalWeight * SystemConstants.SHIPPING_EXPRESS_RATE_PER_KG;
            if (cost < SystemConstants.SHIPPING_EXPRESS_MIN_COST) cost = SystemConstants.SHIPPING_EXPRESS_MIN_COST;
        } else if (method == ShippingMethod.OVERNIGHT) {
            cost = totalWeight * SystemConstants.SHIPPING_OVERNIGHT_RATE_PER_KG;
            if (cost < SystemConstants.SHIPPING_OVERNIGHT_MIN_COST) cost = SystemConstants.SHIPPING_OVERNIGHT_MIN_COST;
        } else if (method == ShippingMethod.PICKUP) {
            cost = 0;
        } else {
            cost = totalWeight * SystemConstants.SHIPPING_REGULAR_RATE_PER_KG;
        }
        return cost;
    }

    public double calculateShippingForOrder(Order order, java.util.List<Product> productCatalog) {
        double totalWeight = 0;
        for (OrderItem item : order.getItems()) {
            for (Product p : productCatalog) {
                if (p.getProductId() == item.getProductId()) {
                    totalWeight += p.getWeight() * item.getQuantity();
                    break;
                }
            }
        }
        return calculateShipping(order.getShippingMethod(), totalWeight);
    }

    public double calculateShippingDetailed(String method, double weight,
                                            String originCity, String destCity,
                                            String destCountry, boolean expedited,
                                            boolean insurance, double declaredValue) {
        double base = calculateShipping(method, weight);

        if (!"Indonesia".equalsIgnoreCase(destCountry)) {
            base = base * SystemConstants.SHIPPING_INTL_MULTIPLIER;
        }

        if (originCity != null && originCity.equalsIgnoreCase(destCity)) {
            base = base * SystemConstants.SHIPPING_SAME_CITY_MULTIPLIER;
        }

        if (expedited) {
            base = base * SystemConstants.SHIPPING_EXPEDITED_MULTIPLIER;
        }

        if (insurance) {
            base = base + (declaredValue * SystemConstants.SHIPPING_INSURANCE_RATE);
        }

        return base;
    }

    public int getEstimatedDeliveryDays(String method) {
        return getEstimatedDeliveryDays(ShippingMethod.fromString(method));
    }

    public int getEstimatedDeliveryDays(ShippingMethod method) {
        if (method == ShippingMethod.REGULAR) return SystemConstants.DELIVERY_DAYS_REGULAR;
        if (method == ShippingMethod.EXPRESS) return SystemConstants.DELIVERY_DAYS_EXPRESS;
        if (method == ShippingMethod.OVERNIGHT) return SystemConstants.DELIVERY_DAYS_OVERNIGHT;
        if (method == ShippingMethod.PICKUP) return SystemConstants.DELIVERY_DAYS_PICKUP;
        return SystemConstants.DELIVERY_DAYS_DEFAULT;
    }
}
