package com.binus.legacystore;

public enum PaymentType {
    CASH,
    CREDIT_CARD,
    BANK_TRANSFER,
    E_WALLET;

    public static PaymentType fromString(String value) {
        if (value == null) return null;
        for (PaymentType type : values()) {
            if (type.name().equals(value)) {
                return type;
            }
        }
        return null;
    }
}
