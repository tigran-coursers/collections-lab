package com.example.collections.support;

public class SupportDeskDemo {

    public static void main(String[] args) {
        SupportDesk desk = new SupportDesk();
        try {
            desk.add(new SupportRequest(1, "Ana", "Cannot log in"));
            desk.add(new SupportRequest(2, "Ben", "Wrong invoice"));
            System.out.println("Processing: " + desk.process());
            System.out.println("Next: " + desk.next());
        } catch (UnsupportedOperationException e) {
            System.out.println("Finish the TODO methods first.");
        }
    }
}
