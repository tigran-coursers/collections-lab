package com.example.collections.calendar;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NavigableMap;
import java.util.Optional;
import java.util.TreeMap;

public class AppointmentCalendar {

    private final NavigableMap<LocalDateTime, Appointment> appointments = new TreeMap<>();

    /** One appointment per time. Returns false, and keeps the first one, if the time is taken. */
    public boolean add(Appointment appointment) {
        throw new UnsupportedOperationException("TODO");
    }

    /** All appointments, earliest first. */
    public List<Appointment> all() {
        throw new UnsupportedOperationException("TODO");
    }

    /** The earliest appointment at or after the time, or empty. */
    public Optional<Appointment> nextAtOrAfter(LocalDateTime time) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Appointments from "from" (included) to "to" (excluded), earliest first.
     * Equal times give an empty list. "from" after "to" throws IllegalArgumentException.
     */
    public List<Appointment> between(LocalDateTime from, LocalDateTime to) {
        throw new UnsupportedOperationException("TODO");
    }
}
