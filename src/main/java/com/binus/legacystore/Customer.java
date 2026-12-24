package com.binus.legacystore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer {

    private int id;
    private String name;
    private String email;
    private String phoneNumber;

    private String street;
    private String city;
    private String postalCode;
    private String country;

    private int customerType;

    private double totalSpent;
    private int yearJoined;
    private boolean isActive;

    private String notes;
    private String referralSource;

    private String taxId;
    private String contactPerson;

    private List<Integer> orderHistory = new ArrayList<>();

    public Customer() {
    }

    public Customer(int id, String name, String email, int customerType) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.customerType = customerType;
        this.isActive = true;
        this.yearJoined = 2024;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getCustomerType() {
        return customerType;
    }

    public void setCustomerType(int customerType) {
        this.customerType = customerType;
    }

    public double getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(double totalSpent) {
        this.totalSpent = totalSpent;
    }

    public int getYearJoined() {
        return yearJoined;
    }

    public void setYearJoined(int yearJoined) {
        this.yearJoined = yearJoined;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getReferralSource() {
        return referralSource;
    }

    public void setReferralSource(String referralSource) {
        this.referralSource = referralSource;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public List<Integer> getOrderHistory() {
        return Collections.unmodifiableList(orderHistory);
    }

    public void addOrderToHistory(int orderId) {
        orderHistory.add(orderId);
    }

    public String getCustomerTypeLabel() {
        if (customerType == 1) return "REGULAR";
        if (customerType == 2) return "MEMBER";
        if (customerType == 3) return "VIP";
        if (customerType == 4) return "CORPORATE";
        return "UNKNOWN";
    }
}
