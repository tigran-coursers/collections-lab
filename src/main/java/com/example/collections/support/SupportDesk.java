package com.example.collections.support;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;

public class SupportDesk {

    private final Queue<SupportRequest> requests = new ArrayDeque<>();

    /** Adds a request to the back of the queue. A null request throws NullPointerException. */
    public void add(SupportRequest request) {
        Objects.requireNonNull(request);
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the next request without removing it, or empty. */
    public Optional<SupportRequest> next() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the next request, or empty. */
    public Optional<SupportRequest> process() {
        throw new UnsupportedOperationException("TODO");
    }

    /** A read-only copy, next request first. */
    public List<SupportRequest> waiting() {
        return List.copyOf(requests);
    }
}
