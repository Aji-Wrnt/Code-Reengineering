package com.binus.legacystore;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class OrderManager {

    private List<Order> orders = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Product> products = new ArrayList<>();

    private int nextOrderId = 1001;

    private EmailService emailService = new EmailService();
    private Logger logger = new Logger("[ORDER]");

    public Order createOrder(int customerId,
                             Map<Integer, Integer> productQuantities,
                             String paymentType,
                             String shippingMethod,
                             String couponCode,
                             boolean isGift,
                             String giftMessage) {

        Customer customer = null;
        for (Customer c : customers) {
            if (c.getId() == customerId) {
                customer = c;
                break;
            }
        }
        if (customer == null) {
            logger.log("ERROR: Customer not found: " + customerId);
            return null;
        }
        if (!customer.isActive()) {
            logger.log("ERROR: Customer is inactive");
            return null;
        }

        Order order = new Order();
        order.setOrderId(nextOrderId++);
        order.setCustomerId(customerId);

        double subtotal = 0;
        double totalWeight = 0;

        for (Map.Entry<Integer, Integer> entry : productQuantities.entrySet()) {
            int productId = entry.getKey();
            int quantity = entry.getValue();

            Product product = null;
            for (Product p : products) {
                if (p.getProductId() == productId) {
                    product = p;
                    break;
                }
            }
            if (product == null) {
                logger.log("Product not found: " + productId);
                continue;
            }
            if (!product.isAvailable()) {
                logger.log("Product not available: " + product.getName());
                continue;
            }
            if (product.getStockQuantity() < quantity) {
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

            product.setStockQuantity(product.getStockQuantity() - quantity);
        }

        if (order.getItems().isEmpty()) {
            logger.log("ERROR: No valid items in order");
            return null;
        }

        double discount = 0;
        if (customer.getCustomerType() == 1) {
            discount = 0;
        } else if (customer.getCustomerType() == 2) {
            discount = subtotal * 0.05;
        } else if (customer.getCustomerType() == 3) {
            discount = subtotal * 0.10;
            if (subtotal > 1000000) {
                discount = subtotal * 0.15;
            }
        } else if (customer.getCustomerType() == 4) {
            discount = subtotal * 0.08;
            if (subtotal > 5000000) {
                discount = subtotal * 0.12;
            }
        }

        if (couponCode != null && !couponCode.isEmpty()) {
            if (couponCode.equals("DISKON10")) {
                discount += subtotal * 0.10;
            } else if (couponCode.equals("DISKON20")) {
                discount += subtotal * 0.20;
            } else if (couponCode.equals("FREESHIP")) {
            } else if (couponCode.equals("NEWUSER")) {
                if (customer.getYearJoined() == Calendar.getInstance().get(Calendar.YEAR)) {
                    discount += subtotal * 0.15;
                }
            }
        }

        double shipping = 0;
        if (shippingMethod.equals("REGULAR")) {
            shipping = totalWeight * 5000;
            if (shipping < 15000) shipping = 15000;
        } else if (shippingMethod.equals("EXPRESS")) {
            shipping = totalWeight * 10000;
            if (shipping < 25000) shipping = 25000;
        } else if (shippingMethod.equals("OVERNIGHT")) {
            shipping = totalWeight * 20000;
            if (shipping < 50000) shipping = 50000;
        } else if (shippingMethod.equals("PICKUP")) {
            shipping = 0;
        }
        if (couponCode != null && couponCode.equals("FREESHIP")) {
            shipping = 0;
        }

        double tax = (subtotal - discount) * 0.11;
        double total = subtotal - discount + shipping + tax;

        boolean paymentSuccess = false;
        if (paymentType.equals("CASH")) {
            paymentSuccess = true;
        } else if (paymentType.equals("CREDIT_CARD")) {
            paymentSuccess = total <= 100000000;
        } else if (paymentType.equals("BANK_TRANSFER")) {
            paymentSuccess = true;
        } else if (paymentType.equals("E_WALLET")) {
            paymentSuccess = total <= 20000000;
        } else {
            logger.log("Unknown payment type: " + paymentType);
            return null;
        }

        if (!paymentSuccess) {
            for (OrderItem item : order.getItems()) {
                for (Product p : products) {
                    if (p.getProductId() == item.getProductId()) {
                        p.setStockQuantity(p.getStockQuantity() + item.getQuantity());
                        break;
                    }
                }
            }
            logger.log("Payment failed for order");
            return null;
        }

        order.setSubtotal(subtotal);
        order.setDiscount(discount);
        order.setShipping(shipping);
        order.setTax(tax);
        order.setTotal(total);
        order.setPaymentType(paymentType);
        order.setShippingMethod(shippingMethod);
        order.setCouponCode(couponCode);
        order.setStatus("PAID");
        order.setGift(isGift);
        order.setGiftMessage(giftMessage);

        customer.setTotalSpent(customer.getTotalSpent() + total);
        customer.addOrderToHistory(order.getOrderId());

        orders.add(order);

        emailService.sendOrderConfirmation(customer, order);

        logger.log("Order created: " + order.getOrderId() + " for " + customer.getName());
        return order;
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
        for (Product p : products) {
            if (p.getProductId() == productId) return p;
        }
        return null;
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
        if (order.getStatus().equals("SHIPPED") || order.getStatus().equals("DELIVERED")) {
            logger.log("Cannot cancel order in status: " + order.getStatus());
            return false;
        }

        for (OrderItem item : order.getItems()) {
            Product p = findProduct(item.getProductId());
            if (p != null) {
                p.setStockQuantity(p.getStockQuantity() + item.getQuantity());
            }
        }

        Customer c = findCustomer(order.getCustomerId());
        if (c != null) {
            c.setTotalSpent(c.getTotalSpent() - order.getTotal());
        }

        order.setStatus("CANCELLED");
        logger.log("Order cancelled: " + orderId);
        return true;
    }

    public boolean shipOrder(int orderId, String trackingNumber) {
        Order order = findOrder(orderId);
        if (order == null) return false;
        if (!order.getStatus().equals("PAID")) {
            logger.log("Order not in PAID status: " + orderId);
            return false;
        }
        order.setStatus("SHIPPED");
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
            if (o.getCustomerId() == customerId && !o.getStatus().equals("CANCELLED")) {
                total += o.getTotal();
            }
        }
        return total;
    }
}
