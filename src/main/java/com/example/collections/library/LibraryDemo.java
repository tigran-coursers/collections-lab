package com.example.collections.library;

public class LibraryDemo {

    public static void main(String[] args) {
        LibraryManager library = new LibraryManager();
        try {
            library.addBook(new Book("B-2", "Ocean Maps", "L. Reed"));
            library.addBook(new Book("B-1", "Clock Towers", "M. Stone"));
            library.registerMember(new Member("M-1", "Ana"));
            library.reserve("M-1", "B-2");
            System.out.println(library.booksSorted());
            System.out.println(library.processNextReservation());
        } catch (UnsupportedOperationException e) {
            System.out.println("Finish the TODO methods first.");
        }
    }
}
