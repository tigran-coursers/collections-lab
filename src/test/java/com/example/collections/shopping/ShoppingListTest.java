package com.example.collections.shopping;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class ShoppingListTest {

    private final ShoppingList list = new ShoppingList();

    private void fill() {
        list.add("milk");
        list.add("bread");
        list.add("milk");
    }

    @Test
    void addsInOrderAndKeepsDuplicates() {
        fill();
        assertEquals(List.of("milk", "bread", "milk"), list.items());
    }

    @Test
    void insertsAtStartMiddleAndEnd() {
        list.addAt(0, "milk");
        list.addAt(1, "tea");
        list.addAt(1, "eggs");
        list.addAt(0, "rice");
        assertEquals(List.of("rice", "milk", "eggs", "tea"), list.items());
    }

    @Test
    void replacesAndReturnsOldProduct() {
        fill();
        assertEquals("bread", list.replace(1, "butter"));
        assertEquals(List.of("milk", "butter", "milk"), list.items());
    }

    @Test
    void findsFirstMatchOnly() {
        fill();
        assertEquals(0, list.indexOf("milk"));
        assertEquals(-1, list.indexOf("Milk"));
    }

    @Test
    void removesByIndex() {
        fill();
        assertEquals("bread", list.removeAt(1));
        assertEquals(List.of("milk", "milk"), list.items());
    }

    @Test
    void removesFirstMatch() {
        fill();
        assertTrue(list.remove("milk"));
        assertEquals(List.of("bread", "milk"), list.items());
        assertFalse(list.remove("tea"));
    }

    @Test
    void emptyListHasNothingToFind() {
        assertEquals(-1, list.indexOf("milk"));
        assertFalse(list.remove("milk"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.removeAt(0));
    }

    @Test
    void rejectsBadIndexAndName() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.addAt(1, "milk"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.replace(0, "milk"));
        assertThrows(IllegalArgumentException.class, () -> list.add(" "));
        assertThrows(IllegalArgumentException.class, () -> list.add(null));
        assertThrows(IllegalArgumentException.class, () -> list.addAt(0, ""));
        list.add("milk");
        assertThrows(IllegalArgumentException.class, () -> list.replace(0, " "));
    }
}
