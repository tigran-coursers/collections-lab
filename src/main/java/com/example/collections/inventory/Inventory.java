package com.example.collections.inventory;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Inventory {

    private final Map<String, Product> products = new HashMap<>();

    /** Returns false, and keeps the old product, if the code already exists. */
    public boolean add(Product product) {
        throw new UnsupportedOperationException("TODO");
    }

    public Optional<Product> find(String code) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Negative stock throws IllegalArgumentException, also for an unknown code.
     * Returns false for an unknown code. Never creates a product.
     */
    public boolean updateStock(String code, int stock) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns false if the code is unknown. */
    public boolean remove(String code) {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        return products.size();
    }
}
