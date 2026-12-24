package com.binus.legacystore;

public class SystemConstants {

    public static final double TAX_RATE = 0.11;

    public static final double MEMBER_DISCOUNT_RATE = 0.05;
    public static final double VIP_DISCOUNT_RATE = 0.10;
    public static final double VIP_HIGH_DISCOUNT_RATE = 0.15;
    public static final double VIP_THRESHOLD_HIGH = 1000000;
    public static final double CORPORATE_DISCOUNT_RATE = 0.08;
    public static final double CORPORATE_HIGH_DISCOUNT_RATE = 0.12;
    public static final double CORPORATE_THRESHOLD_HIGH = 5000000;

    public static final String COUPON_DISKON10 = "DISKON10";
    public static final String COUPON_DISKON20 = "DISKON20";
    public static final String COUPON_FREESHIP = "FREESHIP";
    public static final String COUPON_NEWUSER = "NEWUSER";
    public static final String COUPON_VIPONLY = "VIPONLY";
    public static final String COUPON_CORPORATE5 = "CORPORATE5";

    public static final double COUPON_DISKON10_RATE = 0.10;
    public static final double COUPON_DISKON20_RATE = 0.20;
    public static final double COUPON_NEWUSER_RATE = 0.15;
    public static final double COUPON_VIPONLY_RATE = 0.25;
    public static final double COUPON_CORPORATE5_RATE = 0.05;

    public static final double SHIPPING_REGULAR_RATE_PER_KG = 5000;
    public static final double SHIPPING_REGULAR_MIN_COST = 15000;
    public static final double SHIPPING_EXPRESS_RATE_PER_KG = 10000;
    public static final double SHIPPING_EXPRESS_MIN_COST = 25000;
    public static final double SHIPPING_OVERNIGHT_RATE_PER_KG = 20000;
    public static final double SHIPPING_OVERNIGHT_MIN_COST = 50000;
    public static final double SHIPPING_INTL_MULTIPLIER = 3;
    public static final double SHIPPING_SAME_CITY_MULTIPLIER = 0.8;
    public static final double SHIPPING_EXPEDITED_MULTIPLIER = 1.5;
    public static final double SHIPPING_INSURANCE_RATE = 0.01;

    public static final int DELIVERY_DAYS_REGULAR = 5;
    public static final int DELIVERY_DAYS_EXPRESS = 2;
    public static final int DELIVERY_DAYS_OVERNIGHT = 1;
    public static final int DELIVERY_DAYS_PICKUP = 0;
    public static final int DELIVERY_DAYS_DEFAULT = 7;

    public static final double CREDIT_CARD_LIMIT = 100000000;
    public static final double E_WALLET_LIMIT = 20000000;

    public static final int LOW_STOCK_THRESHOLD = 10;
    public static final int INITIAL_ORDER_ID = 1001;
    public static final int DEFAULT_YEAR_JOINED = 2024;
    public static final int DEFAULT_PRODUCT_STOCK = 100;
    public static final double DEFAULT_PRODUCT_WEIGHT = 1.0;

    public static final int MAX_CART_ITEMS = 100;
    public static final int MAX_RETRY_ATTEMPTS = 3;
    public static final String DEFAULT_TIMEZONE = "Asia/Jakarta";
    public static final boolean ENABLE_AUDIT_LOG = true;
    public static final int CACHE_TTL_SECONDS = 3600;

    public static final boolean FEATURE_LOYALTY_ENABLED = false;
    public static final boolean FEATURE_GIFT_WRAP = false;
    public static final boolean FEATURE_MULTI_CURRENCY = false;
}
