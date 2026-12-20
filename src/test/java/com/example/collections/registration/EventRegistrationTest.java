package com.example.collections.registration;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class EventRegistrationTest {

    private final EventRegistration registration = new EventRegistration();

    @Test
    void registersEachEmailOnce() {
        assertTrue(registration.register("ana@example.com"));
        assertFalse(registration.register("  ANA@Example.com "));
        assertTrue(registration.register("ben@example.com"));
        assertEquals(2, registration.count());
    }

    @Test
    void checksWithNormalizedEmail() {
        registration.register(" Ana@example.com");
        assertTrue(registration.isRegistered("ANA@EXAMPLE.COM"));
        assertFalse(registration.isRegistered("ben@example.com"));
    }

    @Test
    void cancels() {
        registration.register("ana@example.com");
        assertTrue(registration.cancel("Ana@example.com"));
        assertFalse(registration.cancel("ana@example.com"));
        assertEquals(0, registration.count());
    }

    @Test
    void emptyRegistrationHasNoEmails() {
        assertFalse(registration.isRegistered("ana@example.com"));
        assertFalse(registration.cancel("ana@example.com"));
    }

    @Test
    void rejectsInvalidEmail() {
        assertThrows(IllegalArgumentException.class, () -> registration.register("not-an-email"));
        assertThrows(IllegalArgumentException.class, () -> registration.isRegistered(" "));
        assertThrows(IllegalArgumentException.class, () -> registration.cancel(null));
    }
}
