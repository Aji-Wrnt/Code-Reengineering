package com.binus.legacystore;

public class Product {

    public int productId;
    public String name;
    public String description;

    public double price;
    public double weight;

    public int categoryCode;
    public int stockQuantity;

    public String supplierName;
    public String supplierContact;
    public String supplierAddress;

    public boolean isAvailable;

    public boolean isFeatured;
    public double discountPercent;
    public String warehouseLocation;

    public String oldSkuCode;

    public Product() {
    }

    public Product(int id, String name, double price, int categoryCode) {
        this.productId = id;
        this.name = name;
        this.price = price;
        this.categoryCode = categoryCode;
        this.isAvailable = true;
        this.stockQuantity = 100;
        this.weight = 1.0;
    }

    public Product(int id, String name, double price, int categoryCode, double weight, int stock) {
        this.productId = id;
        this.name = name;
        this.price = price;
        this.categoryCode = categoryCode;
        this.weight = weight;
        this.stockQuantity = stock;
        this.isAvailable = true;
    }

    public String getCategoryLabel() {
        if (categoryCode == 1) return "Electronics";
        if (categoryCode == 2) return "Books";
        if (categoryCode == 3) return "Clothing";
        if (categoryCode == 4) return "Food";
        return "Other";
    }
}
