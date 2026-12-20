package com.example.collections.playlist;

public record Song(String title, String artist) {

    public Song {
        if (title == null || title.isBlank() || artist == null || artist.isBlank()) {
            throw new IllegalArgumentException("Title and artist are required");
        }
    }
}
