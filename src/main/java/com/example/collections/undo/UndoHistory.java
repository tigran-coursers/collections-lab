package com.example.collections.undo;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;

public class UndoHistory {

    private final Deque<String> actions = new ArrayDeque<>();

    /** Saves an action. A null or blank action is rejected with IllegalArgumentException. */
    public void save(String action) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the latest action without removing it, or empty. */
    public Optional<String> latest() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the latest action, or empty. */
    public Optional<String> undo() {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        return actions.size();
    }
}
