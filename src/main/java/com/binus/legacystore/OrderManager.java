package com.binus.legacystore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class OrderManager {

    private List<Order> orders = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Product> products = new ArrayList<>();

    private int nextOrderId = SystemConstants.INITIAL_ORDER_ID;

    private InventoryManager inventoryManager = new InventoryManager(products);
    private DiscountCalculator discountCalculator = new DiscountCalculator();
    private ShippingCalculator shippingCalculator = new ShippingCalculator();
    private PaymentProcessor paymentProcessor = new PaymentProcessor();
    private EmailService emailService = new EmailService();
    private Logger logger = new Logger("[ORDER]");

    private record OrderItemsSummary(double subtotal, double totalWeight) {
    }

    private record OrderPricing(double subtotal, double discount, double shipping, double tax, double total) {
    }

    public Order createOrder(int customerId,
                             Map<Integer, Integer> productQuantities,
                             String paymentType,
                             String shippingMethod,
                             String couponCode,
                             boolean isGift,
                             String giftMessage) {
        return createOrder(new CreateOrderRequest(
            customerId,
            productQuantities,
            paymentType,
            shippingMethod,
            couponCode,
            isGift,
            giftMessage
        ));
    }

    public Order createOrder(CreateOrderRequest request) {
        Customer customer = resolveActiveCustomer(request.customerId());
        if (customer == null) {
            return null;
        }

        Order order = new Order();
        order.setOrderId(nextOrderId++);
        order.setCustomerId(request.customerId());

        OrderItemsSummary itemsSummary = populateOrderItems(order, request.productQuantities());
        if (order.getItems().isEmpty()) {
            logger.log("ERROR: No valid items in order");
            return null;
        }

        ShippingMethod parsedShippingMethod = ShippingMethod.fromString(request.shippingMethod());
        OrderPricing pricing = calculatePricing(customer, itemsSummary, parsedShippingMethod, request.couponCode());

        PaymentType parsedPaymentType = PaymentType.fromString(request.paymentType());
        Boolean paymentResult = processOrderPayment(parsedPaymentType, request.paymentType(), customer, pricing.total());
        if (paymentResult == null) {
            return null;
        }
        if (!paymentResult) {
            restoreOrderStock(order);
            logger.log("Payment failed for order");
            return null;
        }

        finalizeOrder(order, customer, pricing, parsedPaymentType, parsedShippingMethod, request);
        return order;
    }

    private Customer resolveActiveCustomer(int customerId) {
        Customer customer = findCustomer(customerId);
        if (customer == null) {
            logger.log("ERROR: Customer not found: " + customerId);
            return null;
        }
        if (!customer.isActive()) {
            logger.log("ERROR: Customer is inactive");
            return null;
        }
        return customer;
    }

    private OrderItemsSummary populateOrderItems(Order order, Map<Integer, Integer> productQuantities) {
        double subtotal = 0;
        double totalWeight = 0;

        for (Map.Entry<Integer, Integer> entry : productQuantities.entrySet()) {
            int productId = entry.getKey();
            int quantity = entry.getValue();

            Product product = inventoryManager.findById(productId);
            if (product == null) {
                logger.log("Product not found: " + productId);
                continue;
            }
            if (!product.isAvailable()) {
                logger.log("Product not available: " + product.getName());
                continue;
            }
            if (!inventoryManager.isInStock(productId, quantity)) {
                logger.log("Insufficient stock for: " + product.getName());
                continue;
            }

            OrderItem item = new OrderItem();
            item.setProductId(productId);
            item.setProductName(product.getName());
            item.setQuantity(quantity);
            item.setUnitPrice(product.getPrice());
            order.addItem(item);

            subtotal += item.getSubtotal();
            totalWeight += product.getWeight() * quantity;

            inventoryManager.reduceStock(productId, quantity);
        }

        return new OrderItemsSummary(subtotal, totalWeight);
    }

    private OrderPricing calculatePricing(Customer customer,
                                          OrderItemsSummary itemsSummary,
                                          ShippingMethod shippingMethod,
                                          String couponCode) {
        double subtotal = itemsSummary.subtotal();
        double discount = discountCalculator.calculateTotalDiscount(customer, subtotal, couponCode);
        double shipping = calculateShippingCost(itemsSummary.totalWeight(), shippingMethod, couponCode);
        double tax = (subtotal - discount) * SystemConstants.TAX_RATE;
        double total = subtotal - discount + shipping + tax;
        return new OrderPricing(subtotal, discount, shipping, tax, total);
    }

    private double calculateShippingCost(double totalWeight, ShippingMethod shippingMethod, String couponCode) {
        if (couponCode != null && couponCode.equals(SystemConstants.COUPON_FREESHIP)) {
            return 0;
        }
        if (shippingMethod == null) {
            return 0;
        }
        return shippingCalculator.calculateShipping(shippingMethod, totalWeight);
    }

    private Boolean processOrderPayment(PaymentType paymentType,
                                        String rawPaymentType,
                                        Customer customer,
                                        double total) {
        if (paymentType == null) {
            logger.log("Unknown payment type: " + rawPaymentType);
            return null;
        }
        return paymentProcessor.processPayment(paymentType, customer, total);
    }

    private void restoreOrderStock(Order order) {
        for (OrderItem item : order.getItems()) {
            inventoryManager.restoreStock(item.getProductId(), item.getQuantity());
        }
    }

    private void finalizeOrder(Order order,
                               Customer customer,
                               OrderPricing pricing,
                               PaymentType paymentType,
                               ShippingMethod shippingMethod,
                               CreateOrderRequest request) {
        order.setSubtotal(pricing.subtotal());
        order.setDiscount(pricing.discount());
        order.setShipping(pricing.shipping());
        order.setTax(pricing.tax());
        order.setTotal(pricing.total());
        order.setPaymentType(paymentType);
        order.setShippingMethod(shippingMethod);
        order.setCouponCode(request.couponCode());
        order.setStatus(OrderStatus.PAID);
        order.setGift(request.isGift());
        order.setGiftMessage(request.giftMessage());

        customer.setTotalSpent(customer.getTotalSpent() + pricing.total());
        customer.addOrderToHistory(order.getOrderId());

        orders.add(order);

        emailService.sendOrderConfirmation(customer, order);

        logger.log("Order created: " + order.getOrderId() + " for " + customer.getName());
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public Customer findCustomer(int customerId) {
        for (Customer c : customers) {
            if (c.getId() == customerId) return c;
        }
        return null;
    }

    public Product findProduct(int productId) {
        return inventoryManager.findById(productId);
    }

    public Order findOrder(int orderId) {
        for (Order o : orders) {
            if (o.getOrderId() == orderId) return o;
        }
        return null;
    }

    public boolean cancelOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            logger.log("Order not found: " + orderId);
            return false;
        }
        if (order.getStatus() == OrderStatus.SHIPPED || order.getStatus() == OrderStatus.DELIVERED) {
            logger.log("Cannot cancel order in status: " + order.getStatus());
            return false;
        }

        restoreOrderStock(order);

        Customer c = findCustomer(order.getCustomerId());
        if (c != null) {
            c.setTotalSpent(c.getTotalSpent() - order.getTotal());
        }

        order.setStatus(OrderStatus.CANCELLED);
        logger.log("Order cancelled: " + orderId);
        return true;
    }

    public boolean shipOrder(int orderId, String trackingNumber) {
        Order order = findOrder(orderId);
        if (order == null) return false;
        if (order.getStatus() != OrderStatus.PAID) {
            logger.log("Order not in PAID status: " + orderId);
            return false;
        }
        order.setStatus(OrderStatus.SHIPPED);
        order.setTrackingNumber(trackingNumber);
        order.setShippedDate(new java.util.Date());
        Customer c = findCustomer(order.getCustomerId());
        if (c != null) {
            emailService.sendShipmentNotification(c, order);
        }
        return true;
    }

    public List<Order> getAllOrders() {
        return Collections.unmodifiableList(orders);
    }

    public List<Customer> getAllCustomers() {
        return Collections.unmodifiableList(customers);
    }

    public List<Product> getAllProducts() {
        return Collections.unmodifiableList(products);
    }

    public double getCustomerTotalSpent(int customerId) {
        Customer c = findCustomer(customerId);
        if (c == null) return 0;
        double total = 0;
        for (Order o : orders) {
            if (o.getCustomerId() == customerId && o.getStatus() != OrderStatus.CANCELLED) {
                total += o.getTotal();
            }
        }
        return total;
    }
}
