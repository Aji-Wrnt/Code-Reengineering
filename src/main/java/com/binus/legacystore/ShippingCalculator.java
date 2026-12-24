package com.binus.legacystore;

public class ShippingCalculator {

    public double calculateShipping(String method, double totalWeight) {
        double cost = 0;
        if (method.equals("REGULAR")) {
            cost = totalWeight * 5000;
            if (cost < 15000) cost = 15000;
        } else if (method.equals("EXPRESS")) {
            cost = totalWeight * 10000;
            if (cost < 25000) cost = 25000;
        } else if (method.equals("OVERNIGHT")) {
            cost = totalWeight * 20000;
            if (cost < 50000) cost = 50000;
        } else if (method.equals("PICKUP")) {
            cost = 0;
        } else {
            cost = totalWeight * 5000;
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
            base = base * 3;
        }

        if (originCity != null && originCity.equalsIgnoreCase(destCity)) {
            base = base * 0.8;
        }

        if (expedited) {
            base = base * 1.5;
        }

        if (insurance) {
            base = base + (declaredValue * 0.01);
        }

        return base;
    }

    public int getEstimatedDeliveryDays(String method) {
        if (method.equals("REGULAR")) return 5;
        if (method.equals("EXPRESS")) return 2;
        if (method.equals("OVERNIGHT")) return 1;
        if (method.equals("PICKUP")) return 0;
        return 7;
    }
}
