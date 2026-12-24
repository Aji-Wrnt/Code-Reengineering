package com.binus.legacystore;

public class PaymentProcessor {

    private Logger logger = new Logger("[PAY]");
    private String lastTransactionId;

    public boolean processPayment(String paymentType, Customer customer, double amount) {
        boolean success;
        if (paymentType.equals("CASH")) {
            success = processCash(amount);
        } else if (paymentType.equals("CREDIT_CARD")) {
            success = processCreditCard(customer, amount);
        } else if (paymentType.equals("BANK_TRANSFER")) {
            success = processBankTransfer(customer);
        } else if (paymentType.equals("E_WALLET")) {
            success = handleEWallet(amount, customer);
        } else {
            logger.log("Unknown payment type: " + paymentType);
            success = false;
        }
        return success;
    }

    public boolean processCash(double amount) {
        logger.log("Processing CASH payment of Rp " + amount);
        return true;
    }

    public boolean processCreditCard(Customer customer, double amount) {
        logger.log("Processing CREDIT_CARD payment for " + customer.getName() + " of Rp " + amount);
        if (amount > 100000000) {
            logger.log("Amount exceeds credit card limit");
            return false;
        }
        return true;
    }

    public boolean processBankTransfer(Customer customer) {
        logger.log("Processing BANK_TRANSFER for " + customer.getName());
        return true;
    }

    public boolean handleEWallet(double amount, Customer customer) {
        logger.log("Handling E_WALLET payment of Rp " + amount + " for " + customer.getName());
        if (amount > 20000000) {
            logger.log("Amount exceeds e-wallet limit");
            return false;
        }
        return true;
    }

    public boolean refundPayment(String paymentType, Customer customer, double amount) {
        logger.log("Refund requested for " + paymentType + " of Rp " + amount);
        return true;
    }

    public String getLastTransactionId() {
        return lastTransactionId;
    }

    public void setLastTransactionId(String lastTransactionId) {
        this.lastTransactionId = lastTransactionId;
    }
}
