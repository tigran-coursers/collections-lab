package com.example.collections.shopping;

public class ShoppingListDemo {

    public static void main(String[] args) {
        ShoppingList list = new ShoppingList();
        try {
            list.add("milk");
            list.add("bread");
            list.addAt(1, "eggs");
            System.out.println(list.items());
        } catch (UnsupportedOperationException e) {
            System.out.println("Finish the TODO methods first.");
        }
    }
}
