package com.binus.legacystore;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

public class OrderManager {

    public List<Order> orders = new ArrayList<>();
    public List<Customer> customers = new ArrayList<>();
    public List<Product> products = new ArrayList<>();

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
            if (c.id == customerId) {
                customer = c;
                break;
            }
        }
        if (customer == null) {
            logger.log("ERROR: Customer not found: " + customerId);
            return null;
        }
        if (!customer.isActive) {
            logger.log("ERROR: Customer is inactive");
            return null;
        }

        Order order = new Order();
        order.orderId = nextOrderId++;
        order.customerId = customerId;

        double subtotal = 0;
        double totalWeight = 0;

        for (Map.Entry<Integer, Integer> entry : productQuantities.entrySet()) {
            int productId = entry.getKey();
            int quantity = entry.getValue();

            Product product = null;
            for (Product p : products) {
                if (p.productId == productId) {
                    product = p;
                    break;
                }
            }
            if (product == null) {
                logger.log("Product not found: " + productId);
                continue;
            }
            if (!product.isAvailable) {
                logger.log("Product not available: " + product.name);
                continue;
            }
            if (product.stockQuantity < quantity) {
                logger.log("Insufficient stock for: " + product.name);
                continue;
            }

            OrderItem item = new OrderItem();
            item.productId = productId;
            item.productName = product.name;
            item.quantity = quantity;
            item.unitPrice = product.price;
            item.subtotal = product.price * quantity;
            order.items.add(item);

            subtotal += item.subtotal;
            totalWeight += product.weight * quantity;

            product.stockQuantity -= quantity;
        }

        if (order.items.isEmpty()) {
            logger.log("ERROR: No valid items in order");
            return null;
        }

        double discount = 0;
        if (customer.customerType == 1) {
            discount = 0;
        } else if (customer.customerType == 2) {
            discount = subtotal * 0.05;
        } else if (customer.customerType == 3) {
            discount = subtotal * 0.10;
            if (subtotal > 1000000) {
                discount = subtotal * 0.15;
            }
        } else if (customer.customerType == 4) {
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
                // free shipping handled below
            } else if (couponCode.equals("NEWUSER")) {
                if (customer.yearJoined == Calendar.getInstance().get(Calendar.YEAR)) {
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
            for (OrderItem item : order.items) {
                for (Product p : products) {
                    if (p.productId == item.productId) {
                        p.stockQuantity += item.quantity;
                        break;
                    }
                }
            }
            logger.log("Payment failed for order");
            return null;
        }

        order.subtotal = subtotal;
        order.discount = discount;
        order.shipping = shipping;
        order.tax = tax;
        order.total = total;
        order.paymentType = paymentType;
        order.shippingMethod = shippingMethod;
        order.couponCode = couponCode;
        order.status = "PAID";
        order.isGift = isGift;
        order.giftMessage = giftMessage;

        customer.totalSpent += total;
        customer.orderHistory.add(order.orderId);

        orders.add(order);

        emailService.sendOrderConfirmation(customer, order);

        logger.log("Order created: " + order.orderId + " for " + customer.name);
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
            if (c.id == customerId) return c;
        }
        return null;
    }

    public Product findProduct(int productId) {
        for (Product p : products) {
            if (p.productId == productId) return p;
        }
        return null;
    }

    public Order findOrder(int orderId) {
        for (Order o : orders) {
            if (o.orderId == orderId) return o;
        }
        return null;
    }

    public boolean cancelOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            logger.log("Order not found: " + orderId);
            return false;
        }
        if (order.status.equals("SHIPPED") || order.status.equals("DELIVERED")) {
            logger.log("Cannot cancel order in status: " + order.status);
            return false;
        }

        for (OrderItem item : order.items) {
            Product p = findProduct(item.productId);
            if (p != null) {
                p.stockQuantity += item.quantity;
            }
        }

        Customer c = findCustomer(order.customerId);
        if (c != null) {
            c.totalSpent -= order.total;
        }

        order.status = "CANCELLED";
        logger.log("Order cancelled: " + orderId);
        return true;
    }

    public boolean shipOrder(int orderId, String trackingNumber) {
        Order order = findOrder(orderId);
        if (order == null) return false;
        if (!order.status.equals("PAID")) {
            logger.log("Order not in PAID status: " + orderId);
            return false;
        }
        order.status = "SHIPPED";
        order.trackingNumber = trackingNumber;
        order.shippedDate = new java.util.Date();
        Customer c = findCustomer(order.customerId);
        if (c != null) {
            emailService.sendShipmentNotification(c, order);
        }
        return true;
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public double getCustomerTotalSpent(int customerId) {
        Customer c = findCustomer(customerId);
        if (c == null) return 0;
        double total = 0;
        for (Order o : orders) {
            if (o.customerId == customerId && !o.status.equals("CANCELLED")) {
                total += o.total;
            }
        }
        return total;
    }
}
