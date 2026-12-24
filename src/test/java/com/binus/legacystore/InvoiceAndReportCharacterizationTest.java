package com.binus.legacystore;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvoiceAndReportCharacterizationTest {

    private OrderManager manager;
    private Customer alice;
    private Order aliceOrder;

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

        Customer bob = new Customer(2, "Bob Santoso", "bob@example.com", CustomerType.VIP);
        bob.setPhoneNumber("0813-1111-2222");
        bob.setStreet("Jl. Thamrin No. 5");
        bob.setCity("Jakarta");
        bob.setPostalCode("10310");
        bob.setCountry("Indonesia");
        manager.addCustomer(bob);

        Customer corp = new Customer(3, "PT Maju Jaya", "purchasing@majujaya.co.id", CustomerType.CORPORATE);
        corp.setPhoneNumber("021-555-0000");
        corp.setStreet("Jl. HR Rasuna Said Kav. 22");
        corp.setCity("Jakarta");
        corp.setPostalCode("12950");
        corp.setCountry("Indonesia");
        corp.setTaxId("01.234.567.8-901.000");
        corp.setContactPerson("Pak Budi");
        manager.addCustomer(corp);

        Customer reguler = new Customer(4, "Citra Dewi", "citra@example.com", CustomerType.REGULAR);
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

        Map<Integer, Integer> aliceCart = new HashMap<>();
        aliceCart.put(101, 1);
        aliceCart.put(102, 2);
        aliceOrder = manager.createOrder(
            1, aliceCart, "CREDIT_CARD", "REGULAR", null, false, null);
    }

    @Test
    void generateInvoice_containsKeyFields() {
        Invoice invoice = new Invoice();
        String output = invoice.generateInvoice(aliceOrder, alice);

        assertTrue(output.contains("INV-" + aliceOrder.getOrderId()));
        assertTrue(output.contains("Alice Wijaya"));
        assertTrue(output.contains(">>> MEMBER <<<"));
        assertTrue(output.contains("Subtotal:"));
        assertTrue(output.contains(String.format("%.2f", aliceOrder.getSubtotal())));
        assertTrue(output.contains("Discount:"));
        assertTrue(output.contains(String.format("%.2f", -aliceOrder.getDiscount())));
        assertTrue(output.contains("Tax (11%):"));
        assertTrue(output.contains(String.format("%.2f", aliceOrder.getTax())));
        assertTrue(output.contains("TOTAL (IDR):"));
        assertTrue(output.contains(String.format("%.2f", aliceOrder.getTotal())));
        assertTrue(output.contains("Status: PAID"));
    }

    @Test
    void reportGenerator_salesCustomerInventory_containHeaders() {
        ReportGenerator rg = new ReportGenerator();

        String salesReport = rg.generateSalesReport(manager.getAllOrders(), manager.getAllCustomers());
        assertTrue(salesReport.contains("SALES REPORT"));
        assertTrue(salesReport.contains("Total Orders: 1"));
        assertTrue(salesReport.contains("Order #" + aliceOrder.getOrderId() + " - PAID"));

        String customerReport = rg.generateCustomerReport(manager.getAllCustomers(), manager.getAllOrders());
        assertTrue(customerReport.contains("CUSTOMER REPORT"));
        assertTrue(customerReport.contains("Total Customers: 4"));
        assertTrue(customerReport.contains("Alice Wijaya (MEMBER)"));

        String inventoryReport = rg.generateInventoryReport(manager.getAllProducts());
        assertTrue(inventoryReport.contains("INVENTORY REPORT"));
        assertTrue(inventoryReport.contains("Total Products: 7"));
        assertTrue(inventoryReport.contains("Laptop Gaming X1 (Electronics)"));
    }
}
