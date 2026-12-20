package com.example.collections.playlist;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public class Playlist {

    private final LinkedList<Song> songs = new LinkedList<>();

    public void addFirst(Song song) {
        throw new UnsupportedOperationException("TODO");
    }

    public void addLast(Song song) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the first song, or empty if there are no songs. */
    public Optional<Song> removeFirst() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the last song, or empty if there are no songs. */
    public Optional<Song> removeLast() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the first song without removing it. */
    public Optional<Song> first() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the last song without removing it. */
    public Optional<Song> last() {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        return songs.size();
    }

    /** A read-only copy, in playing order. */
    public List<Song> songs() {
        return List.copyOf(songs);
    }
}
