package com.example.collections.registration;

import java.util.Locale;

/**
 * Simple rules for this lab only: remove outer spaces and use lower case.
 * A valid email has one '@' with text on both sides and no spaces.
 */
public final class Emails {

    private Emails() {
    }

    public static String normalize(String email) {
        String result = email == null ? "" : email.strip().toLowerCase(Locale.ROOT);
        if (!result.matches("[^@\\s]+@[^@\\s]+")) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }
        return result;
    }
}
