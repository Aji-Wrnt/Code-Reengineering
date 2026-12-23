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
        regular = new Customer(4, "Citra Dewi", "citra@example.com", 1);
        member = new Customer(1, "Alice Wijaya", "alice@example.com", 2);
        vip = new Customer(2, "Bob Santoso", "bob@example.com", 3);
        corporate = new Customer(3, "PT Maju Jaya", "purchasing@majujaya.co.id", 4);
    }

    @Test
    void couponRules_vipOnlyAndCorporate5_matchCalculatorBaseline() {
        assertTrue(calculator.isCouponValid("VIPONLY"));
        assertTrue(calculator.isCouponValid("CORPORATE5"));
        assertFalse(calculator.isCouponValid("UNKNOWN_CODE"));

        // VIPONLY: 25% hanya untuk customerType == 3 (VIP)
        assertEquals(250000.0, calculator.calculateCouponDiscount("VIPONLY", 1000000.0, vip), 0.01);
        assertEquals(0.0, calculator.calculateCouponDiscount("VIPONLY", 1000000.0, member), 0.01);

        // CORPORATE5: 5% hanya untuk customerType == 4 (CORPORATE)
        assertEquals(100000.0, calculator.calculateCouponDiscount("CORPORATE5", 2000000.0, corporate), 0.01);
        assertEquals(0.0, calculator.calculateCouponDiscount("CORPORATE5", 2000000.0, regular), 0.01);

        // Verifikasi diskon dasar per tipe customer dan akumulasi calculateTotalDiscount
        assertEquals(0.0, calculator.calculateCustomerDiscount(regular, 1000000.0), 0.01);
        assertEquals(50000.0, calculator.calculateCustomerDiscount(member, 1000000.0), 0.01);
        assertEquals(100000.0, calculator.calculateCustomerDiscount(vip, 1000000.0), 0.01);
        assertEquals(300000.0, calculator.calculateCustomerDiscount(vip, 2000000.0), 0.01);
        assertEquals(400000.0, calculator.calculateCustomerDiscount(corporate, 5000000.0), 0.01);
        assertEquals(720000.0, calculator.calculateCustomerDiscount(corporate, 6000000.0), 0.01);

        assertEquals(800000.0, calculator.calculateTotalDiscount(vip, 2000000.0, "VIPONLY"), 0.01);
    }
}