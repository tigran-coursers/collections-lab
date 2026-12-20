package com.example.collections.library;

import java.util.List;
import java.util.Optional;

/** Choose your own collections. Add them as private fields. */
public class LibraryManager {

    /** Returns false, and keeps the old book, if the book id already exists. */
    public boolean addBook(Book book) {
        throw new UnsupportedOperationException("TODO");
    }

    public Optional<Book> findBook(String bookId) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns false if a member with this id is already registered. */
    public boolean registerMember(Member member) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isMember(String memberId) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Returns false if the member or the book is unknown, or if the same
     * member is already waiting for the same book.
     */
    public boolean reserve(String memberId, String bookId) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the oldest waiting reservation, or empty. */
    public Optional<Reservation> processNextReservation() {
        throw new UnsupportedOperationException("TODO");
    }

    /** All books sorted by title, then author, then id (normal String order). */
    public List<Book> booksSorted() {
        throw new UnsupportedOperationException("TODO");
    }
}
