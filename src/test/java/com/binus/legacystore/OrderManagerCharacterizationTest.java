package com.binus.legacystore;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderManagerCharacterizationTest {

    private OrderManager manager;
    private Customer alice;
    private Customer bob;
    private Customer corp;
    private Customer reguler;

    @BeforeEach
    void setUp() {
        manager = new OrderManager();

        // Seed data disalin dari Main.java agar skenario konsisten
        alice = new Customer(1, "Alice Wijaya", "alice@example.com", 2);
        alice.phoneNumber = "0812-3456-7890";
        alice.street = "Jl. Sudirman No. 1";
        alice.city = "Jakarta";
        alice.postalCode = "10220";
        alice.country = "Indonesia";
        manager.addCustomer(alice);

        bob = new Customer(2, "Bob Santoso", "bob@example.com", 3);
        bob.phoneNumber = "0813-1111-2222";
        bob.street = "Jl. Thamrin No. 5";
        bob.city = "Jakarta";
        bob.postalCode = "10310";
        bob.country = "Indonesia";
        manager.addCustomer(bob);

        corp = new Customer(3, "PT Maju Jaya", "purchasing@majujaya.co.id", 4);
        corp.phoneNumber = "021-555-0000";
        corp.street = "Jl. HR Rasuna Said Kav. 22";
        corp.city = "Jakarta";
        corp.postalCode = "12950";
        corp.country = "Indonesia";
        corp.taxId = "01.234.567.8-901.000";
        corp.contactPerson = "Pak Budi";
        manager.addCustomer(corp);

        reguler = new Customer(4, "Citra Dewi", "citra@example.com", 1);
        reguler.phoneNumber = "0856-7777-8888";
        reguler.street = "Jl. Margonda Raya No. 100";
        reguler.city = "Depok";
        reguler.postalCode = "16424";
        reguler.country = "Indonesia";
        manager.addCustomer(reguler);

        manager.addProduct(new Product(101, "Laptop Gaming X1", 18500000, 1, 2.5, 10));
        manager.addProduct(new Product(102, "Wireless Mouse",     350000, 1, 0.2, 50));
        manager.addProduct(new Product(103, "Mechanical Keyboard", 1200000, 1, 1.1, 20));
        manager.addProduct(new Product(201, "Clean Code (Book)",  450000, 2, 0.6, 30));
        manager.addProduct(new Product(202, "Refactoring (Book)", 550000, 2, 0.7, 25));
        manager.addProduct(new Product(301, "T-Shirt Polos",      150000, 3, 0.3, 100));
        manager.addProduct(new Product(401, "Kopi Arabika 200g",   95000, 4, 0.2, 80));
    }

    @Test
    void createOrder_memberFlow_matchesBaseline() {
        Map<Integer, Integer> aliceCart = new HashMap<>();
        aliceCart.put(101, 1);
        aliceCart.put(102, 2);

        Order order = manager.createOrder(
            1, aliceCart, "CREDIT_CARD", "REGULAR", null, false, null);

        assertNotNull(order);
        assertEquals(1001, order.orderId);
        assertEquals("PAID", order.status);
        assertEquals(19200000.0, order.subtotal, 0.01);
        assertEquals(960000.0, order.discount, 0.01);
        // berat = 2.5 + (0.2 * 2) = 2.9 -> 2.9 * 5000 = 14500 < 15000 (min REGULAR)
        assertEquals(15000.0, order.shipping, 0.01);
        assertEquals(2006400.0, order.tax, 0.01);
        assertEquals(20261400.0, order.total, 0.01);

        assertEquals(9, manager.findProduct(101).stockQuantity);
        assertEquals(48, manager.findProduct(102).stockQuantity);
        assertEquals(20261400.0, alice.totalSpent, 0.01);
        assertEquals(1, alice.orderHistory.size());
        assertEquals(1, manager.getAllOrders().size());
    }

    @Test
    void createOrder_unknownPayment_knownLegacyStockLeak() {
        Map<Integer, Integer> cart = new HashMap<>();
        cart.put(301, 2);

        Order order = manager.createOrder(
            4, cart, "CRYPTO", "PICKUP", null, false, null);

        // Known legacy bug: return null tanpa mengembalikan stok yang sudah dikurangi
        assertNull(order);
        assertEquals(98, manager.findProduct(301).stockQuantity);
        assertEquals(0, manager.getAllOrders().size());
        assertEquals(0.0, reguler.totalSpent, 0.01);
    }

    @Test
    void cancelOrder_calledTwice_knownLegacyDoubleCancel() {
        Map<Integer, Integer> citraCart = new HashMap<>();
        citraCart.put(301, 1);
        citraCart.put(401, 2);

        Order citraOrder = manager.createOrder(
            4, citraCart, "CASH", "PICKUP", null, true, "Happy birthday!");

        assertNotNull(citraOrder);
        assertEquals(377400.0, citraOrder.total, 0.01);
        assertEquals(99, manager.findProduct(301).stockQuantity);
        assertEquals(78, manager.findProduct(401).stockQuantity);
        assertEquals(377400.0, reguler.totalSpent, 0.01);

        boolean firstCancel = manager.cancelOrder(citraOrder.orderId);
        assertTrue(firstCancel);
        assertEquals("CANCELLED", citraOrder.status);
        assertEquals(100, manager.findProduct(301).stockQuantity);
        assertEquals(80, manager.findProduct(401).stockQuantity);
        assertEquals(0.0, reguler.totalSpent, 0.01);

        // Known legacy bug: cancelOrder tidak menolak status CANCELLED
        boolean secondCancel = manager.cancelOrder(citraOrder.orderId);
        assertTrue(secondCancel);
        assertEquals("CANCELLED", citraOrder.status);
        assertEquals(101, manager.findProduct(301).stockQuantity);
        assertEquals(82, manager.findProduct(401).stockQuantity);
        assertEquals(-377400.0, reguler.totalSpent, 0.01);
    }
}