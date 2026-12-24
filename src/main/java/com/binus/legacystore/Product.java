package com.binus.legacystore;

public class Product {

    private int productId;
    private String name;
    private String description;

    private double price;
    private double weight;

    private int categoryCode;
    private int stockQuantity;

    private String supplierName;
    private String supplierContact;
    private String supplierAddress;

    private boolean isAvailable;

    private boolean isFeatured;
    private double discountPercent;
    private String warehouseLocation;

    private String oldSkuCode;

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

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(int categoryCode) {
        this.categoryCode = categoryCode;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierContact() {
        return supplierContact;
    }

    public void setSupplierContact(String supplierContact) {
        this.supplierContact = supplierContact;
    }

    public String getSupplierAddress() {
        return supplierAddress;
    }

    public void setSupplierAddress(String supplierAddress) {
        this.supplierAddress = supplierAddress;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public boolean isFeatured() {
        return isFeatured;
    }

    public void setFeatured(boolean featured) {
        isFeatured = featured;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        this.discountPercent = discountPercent;
    }

    public String getWarehouseLocation() {
        return warehouseLocation;
    }

    public void setWarehouseLocation(String warehouseLocation) {
        this.warehouseLocation = warehouseLocation;
    }

    public String getOldSkuCode() {
        return oldSkuCode;
    }

    public void setOldSkuCode(String oldSkuCode) {
        this.oldSkuCode = oldSkuCode;
    }

    public String getCategoryLabel() {
        if (categoryCode == 1) return "Electronics";
        if (categoryCode == 2) return "Books";
        if (categoryCode == 3) return "Clothing";
        if (categoryCode == 4) return "Food";
        return "Other";
    }
}
