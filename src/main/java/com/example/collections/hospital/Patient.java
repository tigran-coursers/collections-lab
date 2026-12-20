package com.example.collections.hospital;

import java.util.Objects;

/** A fictional patient. A smaller arrival number means an earlier arrival. */
public record Patient(String name, Urgency urgency, long arrival) {

    public Patient {
        Objects.requireNonNull(name);
        Objects.requireNonNull(urgency);
    }
}
