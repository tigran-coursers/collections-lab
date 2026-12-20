package com.example.collections.inventory;

public class InventoryDemo {

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        try {
            inventory.add(new Product("P-1", "Keyboard", 5));
            inventory.updateStock("P-1", 8);
            System.out.println(inventory.find("P-1"));
        } catch (UnsupportedOperationException e) {
            System.out.println("Finish the TODO methods first.");
        }
    }
}
