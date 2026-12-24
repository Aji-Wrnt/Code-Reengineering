package com.binus.legacystore;

import java.util.Collections;
import java.util.List;

public class InventoryManager {

    private List<Product> products;

    public InventoryManager(List<Product> products) {
        this.products = products;
    }

    public Product findById(int productId) {
        for (Product p : products) {
            if (p.getProductId() == productId) return p;
        }
        return null;
    }

    public boolean isInStock(int productId, int quantity) {
        Product p = findById(productId);
        return p != null && p.getStockQuantity() >= quantity;
    }

    public void reduceStock(int productId, int quantity) {
        Product p = findById(productId);
        if (p != null) {
            p.setStockQuantity(p.getStockQuantity() - quantity);
        }
    }

    public void restoreStock(int productId, int quantity) {
        Product p = findById(productId);
        if (p != null) {
            p.setStockQuantity(p.getStockQuantity() + quantity);
        }
    }

    public int getStockLevel(int productId) {
        Product p = findById(productId);
        if (p == null) return 0;
        return p.getStockQuantity();
    }

    public List<Product> getAllProducts() {
        return Collections.unmodifiableList(products);
    }
}
