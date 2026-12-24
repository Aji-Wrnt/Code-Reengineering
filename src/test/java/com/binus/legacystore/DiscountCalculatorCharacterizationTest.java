package com.binus.legacystore;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountCalculatorCharacterizationTest {

    private DiscountCalculator calculator;
    private Customer regular;
    private Customer member;
    private Customer vip;
    private Customer corporate;

    @BeforeEach
    void setUp() {
        calculator = new DiscountCalculator();
        regular = new Customer(4, "Citra Dewi", "citra@example.com", CustomerType.REGULAR);
        member = new Customer(1, "Alice Wijaya", "alice@example.com", CustomerType.MEMBER);
        vip = new Customer(2, "Bob Santoso", "bob@example.com", CustomerType.VIP);
        corporate = new Customer(3, "PT Maju Jaya", "purchasing@majujaya.co.id", CustomerType.CORPORATE);
    }

    @Test
    void couponRules_vipOnlyAndCorporate5_matchCalculatorBaseline() {
        assertTrue(calculator.isCouponValid("VIPONLY"));
        assertTrue(calculator.isCouponValid("CORPORATE5"));
        assertFalse(calculator.isCouponValid("UNKNOWN_CODE"));

        assertEquals(250000.0, calculator.calculateCouponDiscount("VIPONLY", 1000000.0, vip), 0.01);
        assertEquals(0.0, calculator.calculateCouponDiscount("VIPONLY", 1000000.0, member), 0.01);

        assertEquals(100000.0, calculator.calculateCouponDiscount("CORPORATE5", 2000000.0, corporate), 0.01);
        assertEquals(0.0, calculator.calculateCouponDiscount("CORPORATE5", 2000000.0, regular), 0.01);

        assertEquals(0.0, calculator.calculateCustomerDiscount(regular, 1000000.0), 0.01);
        assertEquals(50000.0, calculator.calculateCustomerDiscount(member, 1000000.0), 0.01);
        assertEquals(100000.0, calculator.calculateCustomerDiscount(vip, 1000000.0), 0.01);
        assertEquals(300000.0, calculator.calculateCustomerDiscount(vip, 2000000.0), 0.01);
        assertEquals(400000.0, calculator.calculateCustomerDiscount(corporate, 5000000.0), 0.01);
        assertEquals(720000.0, calculator.calculateCustomerDiscount(corporate, 6000000.0), 0.01);

        assertEquals(800000.0, calculator.calculateTotalDiscount(vip, 2000000.0, "VIPONLY"), 0.01);
    }
}