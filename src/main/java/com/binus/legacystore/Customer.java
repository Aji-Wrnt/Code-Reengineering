package com.binus.legacystore;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    public int id;
    public String name;
    public String email;
    public String phoneNumber;

    public String street;
    public String city;
    public String postalCode;
    public String country;

    public int customerType;

    public double totalSpent;
    public int yearJoined;
    public boolean isActive;

    public String notes;
    public String referralSource;

    public String taxId;
    public String contactPerson;

    public List<Integer> orderHistory = new ArrayList<>();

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

    public String getCustomerTypeLabel() {
        if (customerType == 1) return "REGULAR";
        if (customerType == 2) return "MEMBER";
        if (customerType == 3) return "VIP";
        if (customerType == 4) return "CORPORATE";
        return "UNKNOWN";
    }
}
