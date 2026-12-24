package com.binus.legacystore;

public class Product {

    private int productId;
    private String name;
    private String description;

    private double price;
    private double weight;

    private ProductCategory category;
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

    public Product(int id, String name, double price, ProductCategory category) {
        this.productId = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.isAvailable = true;
        this.stockQuantity = SystemConstants.DEFAULT_PRODUCT_STOCK;
        this.weight = SystemConstants.DEFAULT_PRODUCT_WEIGHT;
    }

    public Product(int id, String name, double price, ProductCategory category, double weight, int stock) {
        this.productId = id;
        this.name = name;
        this.price = price;
        this.category = category;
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

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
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
        if (category == null) return ProductCategory.OTHER.getLabel();
        return category.getLabel();
    }
}
