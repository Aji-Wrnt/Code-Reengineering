package com.binus.legacystore;

public enum ShippingMethod {
    REGULAR,
    EXPRESS,
    OVERNIGHT,
    PICKUP;

    public static ShippingMethod fromString(String value) {
        if (value == null) return null;
        for (ShippingMethod method : values()) {
            if (method.name().equals(value)) {
                return method;
            }
        }
        return null;
    }
}
