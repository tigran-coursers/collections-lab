package com.example.collections.undo;

public class UndoHistoryDemo {

    public static void main(String[] args) {
        UndoHistory history = new UndoHistory();
        try {
            history.save("type Hello");
            history.save("make bold");
            System.out.println("Undo: " + history.undo());
            System.out.println("Latest: " + history.latest());
        } catch (UnsupportedOperationException e) {
            System.out.println("Finish the TODO methods first.");
        }
    }
}
