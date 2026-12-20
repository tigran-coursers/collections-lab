package com.example.collections.registration;

public class EventRegistrationDemo {

    public static void main(String[] args) {
        EventRegistration registration = new EventRegistration();
        try {
            System.out.println(registration.register("ana@example.com"));
            System.out.println(registration.register("  ANA@example.com "));
            System.out.println("Count: " + registration.count());
        } catch (UnsupportedOperationException e) {
            System.out.println("Finish the TODO methods first.");
        }
    }
}
