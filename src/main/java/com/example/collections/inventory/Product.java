package com.example.collections.inventory;

public record Product(String code, String name, int stock) {

    public Product {
        if (code == null || code.isBlank() || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Code and name are required");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
    }

    public Product withStock(int newStock) {
        return new Product(code, name, newStock);
    }
}
