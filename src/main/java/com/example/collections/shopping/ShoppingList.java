package com.example.collections.shopping;

import java.util.ArrayList;
import java.util.List;

public class ShoppingList {

    private final List<String> items = new ArrayList<>();

    /** Adds a product at the end. */
    public void add(String product) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Inserts a product at the index (0..size). */
    public void addAt(int index, String product) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Replaces the product at the index and returns the old one. */
    public String replace(int index, String product) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the first index of the product, or -1. */
    public int indexOf(String product) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes the product at the index and returns it. */
    public String removeAt(int index) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes the first matching product. Returns false if it is not in the list. */
    public boolean remove(String product) {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        return items.size();
    }

    /** A read-only copy, in list order. */
    public List<String> items() {
        return List.copyOf(items);
    }

    private static String requireName(String product) {
        if (product == null || product.isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }
        return product;
    }
}
