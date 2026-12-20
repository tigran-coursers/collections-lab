package com.example.collections.calendar;

import java.time.LocalDateTime;
import java.util.Objects;

public record Appointment(LocalDateTime time, String title) {

    public Appointment {
        Objects.requireNonNull(time);
        Objects.requireNonNull(title);
    }
}
