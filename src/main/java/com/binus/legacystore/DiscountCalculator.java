package com.binus.legacystore;

public class DiscountCalculator {

    public double calculateCustomerDiscount(Customer customer, double subtotal) {
        double discount = 0;
        if (customer.getCustomerType() == CustomerType.REGULAR) {
            discount = 0;
        } else if (customer.getCustomerType() == CustomerType.MEMBER) {
            discount = subtotal * SystemConstants.MEMBER_DISCOUNT_RATE;
        } else if (customer.getCustomerType() == CustomerType.VIP) {
            discount = subtotal * SystemConstants.VIP_DISCOUNT_RATE;
            if (subtotal > SystemConstants.VIP_THRESHOLD_HIGH) {
                discount = subtotal * SystemConstants.VIP_HIGH_DISCOUNT_RATE;
            }
        } else if (customer.getCustomerType() == CustomerType.CORPORATE) {
            discount = subtotal * SystemConstants.CORPORATE_DISCOUNT_RATE;
            if (subtotal > SystemConstants.CORPORATE_THRESHOLD_HIGH) {
                discount = subtotal * SystemConstants.CORPORATE_HIGH_DISCOUNT_RATE;
            }
        }
        return discount;
    }

    public double calculateCouponDiscount(String couponCode, double subtotal, Customer customer) {
        if (couponCode == null || couponCode.isEmpty()) return 0;

        if (couponCode.equals(SystemConstants.COUPON_DISKON10)) {
            return subtotal * SystemConstants.COUPON_DISKON10_RATE;
        } else if (couponCode.equals(SystemConstants.COUPON_DISKON20)) {
            return subtotal * SystemConstants.COUPON_DISKON20_RATE;
        } else if (couponCode.equals(SystemConstants.COUPON_FREESHIP)) {
            return 0;
        } else if (couponCode.equals(SystemConstants.COUPON_NEWUSER)) {
            if (customer.getYearJoined() == java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)) {
                return subtotal * SystemConstants.COUPON_NEWUSER_RATE;
            }
            return 0;
        } else if (couponCode.equals(SystemConstants.COUPON_VIPONLY)) {
            if (customer.getCustomerType() == CustomerType.VIP) {
                return subtotal * SystemConstants.COUPON_VIPONLY_RATE;
            }
            return 0;
        } else if (couponCode.equals(SystemConstants.COUPON_CORPORATE5)) {
            if (customer.getCustomerType() == CustomerType.CORPORATE) {
                return subtotal * SystemConstants.COUPON_CORPORATE5_RATE;
            }
            return 0;
        }
        return 0;
    }

    public double calculateTotalDiscount(Customer customer, double subtotal, String couponCode) {
        return calculateCustomerDiscount(customer, subtotal)
             + calculateCouponDiscount(couponCode, subtotal, customer);
    }

    public boolean isCouponValid(String couponCode) {
        if (couponCode == null) return false;
        return couponCode.equals(SystemConstants.COUPON_DISKON10)
            || couponCode.equals(SystemConstants.COUPON_DISKON20)
            || couponCode.equals(SystemConstants.COUPON_FREESHIP)
            || couponCode.equals(SystemConstants.COUPON_NEWUSER)
            || couponCode.equals(SystemConstants.COUPON_VIPONLY)
            || couponCode.equals(SystemConstants.COUPON_CORPORATE5);
    }
}
