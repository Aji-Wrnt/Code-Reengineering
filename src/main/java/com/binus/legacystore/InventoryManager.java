package com.binus.legacystore;

import java.util.List;

public class InventoryManager {

    private List<Product> products;

    public InventoryManager(List<Product> products) {
        this.products = products;
    }

    public Product findById(int productId) {
        for (Product p : products) {
            if (p.productId == productId) return p;
        }
        return null;
    }

    public boolean isInStock(int productId, int quantity) {
        Product p = findById(productId);
        return p != null && p.stockQuantity >= quantity;
    }

    public void reduceStock(int productId, int quantity) {
        Product p = findById(productId);
        if (p != null) {
            p.stockQuantity = p.stockQuantity - quantity;
        }
    }

    public void restoreStock(int productId, int quantity) {
        Product p = findById(productId);
        if (p != null) {
            p.stockQuantity = p.stockQuantity + quantity;
        }
    }

    public int getStockLevel(int productId) {
        Product p = findById(productId);
        if (p == null) return 0;
        return p.stockQuantity;
    }

    public List<Product> getAllProducts() {
        return products;
    }
}
