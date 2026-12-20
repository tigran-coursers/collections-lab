package com.example.collections.library;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class LibraryManagerTest {

    private final LibraryManager library = new LibraryManager();
    private final Book ocean = new Book("B-2", "Ocean Maps", "L. Reed");
    private final Book clock = new Book("B-1", "Clock Towers", "M. Stone");

    private void fill() {
        library.addBook(ocean);
        library.addBook(clock);
        library.registerMember(new Member("M-1", "Ana"));
        library.registerMember(new Member("M-2", "Ben"));
    }

    @Test
    void findsBooksById() {
        fill();
        assertEquals(Optional.of(ocean), library.findBook("B-2"));
        assertEquals(Optional.empty(), library.findBook("B-9"));
    }

    @Test
    void duplicateBookIdKeepsOldBook() {
        assertTrue(library.addBook(ocean));
        assertFalse(library.addBook(new Book("B-2", "Other", "Nobody")));
        assertEquals(List.of(ocean), library.booksSorted());
    }

    @Test
    void membersAreUniqueById() {
        assertTrue(library.registerMember(new Member("M-1", "Ana")));
        assertFalse(library.registerMember(new Member("M-1", "Other")));
        assertTrue(library.isMember("M-1"));
        assertFalse(library.isMember("M-9"));
    }

    @Test
    void reservationsAreProcessedInArrivalOrder() {
        fill();
        assertTrue(library.reserve("M-2", "B-2"));
        assertTrue(library.reserve("M-1", "B-2"));
        assertTrue(library.reserve("M-2", "B-1"));
        assertEquals(Optional.of(new Reservation("M-2", "B-2")), library.processNextReservation());
        assertEquals(Optional.of(new Reservation("M-1", "B-2")), library.processNextReservation());
        assertEquals(Optional.of(new Reservation("M-2", "B-1")), library.processNextReservation());
        assertEquals(Optional.empty(), library.processNextReservation());
    }

    @Test
    void rejectsUnknownAndDuplicateReservations() {
        fill();
        assertFalse(library.reserve("M-9", "B-1"));
        assertFalse(library.reserve("M-1", "B-9"));
        assertTrue(library.reserve("M-1", "B-1"));
        assertFalse(library.reserve("M-1", "B-1"));
        library.processNextReservation();
        assertTrue(library.reserve("M-1", "B-1"));
    }

    @Test
    void sortsByTitleThenAuthorThenId() {
        Book third = new Book("B-3", "Atlas", "Z. Young");
        Book second = new Book("B-5", "Atlas", "A. Old");
        Book first = new Book("B-4", "Atlas", "A. Old");
        for (Book book : List.of(ocean, third, clock, second, first)) {
            library.addBook(book);
        }
        assertEquals(List.of(first, second, third, clock, ocean), library.booksSorted());
    }

    @Test
    void emptyLibraryGivesEmptyResults() {
        assertEquals(List.of(), library.booksSorted());
        assertEquals(Optional.empty(), library.processNextReservation());
        assertFalse(library.reserve("M-1", "B-1"));
    }
}
