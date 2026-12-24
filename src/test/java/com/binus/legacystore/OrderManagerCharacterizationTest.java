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

        alice = new Customer(1, "Alice Wijaya", "alice@example.com", CustomerType.MEMBER);
        alice.setPhoneNumber("0812-3456-7890");
        alice.setStreet("Jl. Sudirman No. 1");
        alice.setCity("Jakarta");
        alice.setPostalCode("10220");
        alice.setCountry("Indonesia");
        manager.addCustomer(alice);

        bob = new Customer(2, "Bob Santoso", "bob@example.com", CustomerType.VIP);
        bob.setPhoneNumber("0813-1111-2222");
        bob.setStreet("Jl. Thamrin No. 5");
        bob.setCity("Jakarta");
        bob.setPostalCode("10310");
        bob.setCountry("Indonesia");
        manager.addCustomer(bob);

        corp = new Customer(3, "PT Maju Jaya", "purchasing@majujaya.co.id", CustomerType.CORPORATE);
        corp.setPhoneNumber("021-555-0000");
        corp.setStreet("Jl. HR Rasuna Said Kav. 22");
        corp.setCity("Jakarta");
        corp.setPostalCode("12950");
        corp.setCountry("Indonesia");
        corp.setTaxId("01.234.567.8-901.000");
        corp.setContactPerson("Pak Budi");
        manager.addCustomer(corp);

        reguler = new Customer(4, "Citra Dewi", "citra@example.com", CustomerType.REGULAR);
        reguler.setPhoneNumber("0856-7777-8888");
        reguler.setStreet("Jl. Margonda Raya No. 100");
        reguler.setCity("Depok");
        reguler.setPostalCode("16424");
        reguler.setCountry("Indonesia");
        manager.addCustomer(reguler);

        manager.addProduct(new Product(101, "Laptop Gaming X1", 18500000, ProductCategory.ELECTRONICS, 2.5, 10));
        manager.addProduct(new Product(102, "Wireless Mouse",     350000, ProductCategory.ELECTRONICS, 0.2, 50));
        manager.addProduct(new Product(103, "Mechanical Keyboard", 1200000, ProductCategory.ELECTRONICS, 1.1, 20));
        manager.addProduct(new Product(201, "Clean Code (Book)",  450000, ProductCategory.BOOKS, 0.6, 30));
        manager.addProduct(new Product(202, "Refactoring (Book)", 550000, ProductCategory.BOOKS, 0.7, 25));
        manager.addProduct(new Product(301, "T-Shirt Polos",      150000, ProductCategory.CLOTHING, 0.3, 100));
        manager.addProduct(new Product(401, "Kopi Arabika 200g",   95000, ProductCategory.FOOD, 0.2, 80));
    }

    @Test
    void createOrder_memberFlow_matchesBaseline() {
        Map<Integer, Integer> aliceCart = new HashMap<>();
        aliceCart.put(101, 1);
        aliceCart.put(102, 2);

        Order order = manager.createOrder(
            1, aliceCart, "CREDIT_CARD", "REGULAR", null, false, null);

        assertNotNull(order);
        assertEquals(1001, order.getOrderId());
        assertEquals(OrderStatus.PAID, order.getStatus());
        assertEquals(19200000.0, order.getSubtotal(), 0.01);
        assertEquals(960000.0, order.getDiscount(), 0.01);
        assertEquals(15000.0, order.getShipping(), 0.01);
        assertEquals(2006400.0, order.getTax(), 0.01);
        assertEquals(20261400.0, order.getTotal(), 0.01);

        assertEquals(9, manager.findProduct(101).getStockQuantity());
        assertEquals(48, manager.findProduct(102).getStockQuantity());
        assertEquals(20261400.0, alice.getTotalSpent(), 0.01);
        assertEquals(1, alice.getOrderHistory().size());
        assertEquals(1, manager.getAllOrders().size());
    }

    @Test
    void createOrder_unknownPayment_knownLegacyStockLeak() {
        Map<Integer, Integer> cart = new HashMap<>();
        cart.put(301, 2);

        Order order = manager.createOrder(
            4, cart, "CRYPTO", "PICKUP", null, false, null);

        assertNull(order);
        assertEquals(98, manager.findProduct(301).getStockQuantity());
        assertEquals(0, manager.getAllOrders().size());
        assertEquals(0.0, reguler.getTotalSpent(), 0.01);
    }

    @Test
    void cancelOrder_calledTwice_knownLegacyDoubleCancel() {
        Map<Integer, Integer> citraCart = new HashMap<>();
        citraCart.put(301, 1);
        citraCart.put(401, 2);

        Order citraOrder = manager.createOrder(
            4, citraCart, "CASH", "PICKUP", null, true, "Happy birthday!");

        assertNotNull(citraOrder);
        assertEquals(377400.0, citraOrder.getTotal(), 0.01);
        assertEquals(99, manager.findProduct(301).getStockQuantity());
        assertEquals(78, manager.findProduct(401).getStockQuantity());
        assertEquals(377400.0, reguler.getTotalSpent(), 0.01);

        boolean firstCancel = manager.cancelOrder(citraOrder.getOrderId());
        assertTrue(firstCancel);
        assertEquals(OrderStatus.CANCELLED, citraOrder.getStatus());
        assertEquals(100, manager.findProduct(301).getStockQuantity());
        assertEquals(80, manager.findProduct(401).getStockQuantity());
        assertEquals(0.0, reguler.getTotalSpent(), 0.01);

        boolean secondCancel = manager.cancelOrder(citraOrder.getOrderId());
        assertTrue(secondCancel);
        assertEquals(OrderStatus.CANCELLED, citraOrder.getStatus());
        assertEquals(101, manager.findProduct(301).getStockQuantity());
        assertEquals(82, manager.findProduct(401).getStockQuantity());
        assertEquals(-377400.0, reguler.getTotalSpent(), 0.01);
    }
}
