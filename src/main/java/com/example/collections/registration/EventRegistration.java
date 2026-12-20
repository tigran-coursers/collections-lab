package com.example.collections.registration;

import java.util.HashSet;
import java.util.Set;

public class EventRegistration {

    private final Set<String> emails = new HashSet<>();

    /** Returns false if the email is already registered. */
    public boolean register(String email) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isRegistered(String email) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns false if the email was not registered. */
    public boolean cancel(String email) {
        throw new UnsupportedOperationException("TODO");
    }

    public int count() {
        return emails.size();
    }
}
