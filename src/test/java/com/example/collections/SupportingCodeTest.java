package com.example.collections;

import com.example.collections.inventory.Product;
import com.example.collections.playlist.Playlist;
import com.example.collections.playlist.Song;
import com.example.collections.registration.Emails;
import com.example.collections.registration.Ticket;
import com.example.collections.shopping.ShoppingList;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Checks the provided code. These tests pass before any TODO is done. */
@Tag("support")
class SupportingCodeTest {

    @Test
    void normalizesEmails() {
        assertEquals("ana@example.com", Emails.normalize("  Ana@Example.COM "));
        assertThrows(IllegalArgumentException.class, () -> Emails.normalize("ana"));
        assertThrows(IllegalArgumentException.class, () -> Emails.normalize(null));
    }

    @Test
    void domainObjectsValidateInput() {
        assertThrows(IllegalArgumentException.class, () -> new Song(" ", "Nova"));
        assertThrows(IllegalArgumentException.class, () -> new Product("P-1", "Mouse", -1));
        assertThrows(IllegalArgumentException.class, () -> new Product("", "Mouse", 1));
        assertEquals(3, new Product("P-1", "Mouse", 1).withStock(3).stock());
        assertEquals("JAVA seat 7 (Ana)", new Ticket("JAVA", 7, "Ana").toString());
    }

    @Test
    void newCollectionsAreEmpty() {
        assertEquals(List.of(), new ShoppingList().items());
        assertEquals(0, new Playlist().size());
    }
}
