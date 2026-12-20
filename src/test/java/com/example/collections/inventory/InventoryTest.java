package com.example.collections.inventory;

import java.util.Optional;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class InventoryTest {

    private final Inventory inventory = new Inventory();
    private final Product keyboard = new Product("P-1", "Keyboard", 5);

    @Test
    void addsAndFinds() {
        assertTrue(inventory.add(keyboard));
        assertEquals(Optional.of(keyboard), inventory.find("P-1"));
    }

    @Test
    void duplicateCodeKeepsOldProduct() {
        inventory.add(keyboard);
        assertFalse(inventory.add(new Product("P-1", "Mouse", 2)));
        assertEquals(Optional.of(keyboard), inventory.find("P-1"));
        assertEquals(1, inventory.size());
    }

    @Test
    void codesWithSameHashAreDifferentKeys() {
        inventory.add(new Product("Aa", "Cable", 1));
        inventory.add(new Product("BB", "Lamp", 2));
        assertEquals("Cable", inventory.find("Aa").orElseThrow().name());
        assertEquals("Lamp", inventory.find("BB").orElseThrow().name());
    }

    @Test
    void updatesStock() {
        inventory.add(keyboard);
        assertTrue(inventory.updateStock("P-1", 0));
        assertEquals(0, inventory.find("P-1").orElseThrow().stock());
    }

    @Test
    void rejectsNegativeStock() {
        inventory.add(keyboard);
        assertThrows(IllegalArgumentException.class, () -> inventory.updateStock("P-1", -1));
        assertThrows(IllegalArgumentException.class, () -> inventory.updateStock("P-9", -1));
        assertEquals(Optional.of(keyboard), inventory.find("P-1"));
    }

    @Test
    void unknownCodeChangesNothing() {
        assertEquals(Optional.empty(), inventory.find("P-9"));
        assertFalse(inventory.updateStock("P-9", 1));
        assertFalse(inventory.remove("P-9"));
        assertEquals(0, inventory.size());
    }

    @Test
    void removes() {
        inventory.add(keyboard);
        assertTrue(inventory.remove("P-1"));
        assertEquals(Optional.empty(), inventory.find("P-1"));
    }
}
