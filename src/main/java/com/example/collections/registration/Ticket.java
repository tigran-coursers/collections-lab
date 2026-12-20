package com.example.collections.registration;

import java.util.Objects;

/**
 * Immutable. Two tickets are the same ticket when they have the same
 * event code and seat number. The holder name does not matter.
 */
public final class Ticket {

    private final String eventCode;
    private final int seat;
    private final String holder;

    public Ticket(String eventCode, int seat, String holder) {
        this.eventCode = Objects.requireNonNull(eventCode);
        this.seat = seat;
        this.holder = Objects.requireNonNull(holder);
    }

    public String eventCode() {
        return eventCode;
    }

    public int seat() {
        return seat;
    }

    public String holder() {
        return holder;
    }

    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public String toString() {
        return eventCode + " seat " + seat + " (" + holder + ")";
    }
}
