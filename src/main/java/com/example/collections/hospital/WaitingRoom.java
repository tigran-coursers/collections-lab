package com.example.collections.hospital;

import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Queue;

public class WaitingRoom {

    private final Queue<Patient> patients = new PriorityQueue<>(new PatientOrder());
    private long nextArrival = 1;

    /** Creates a patient with the next arrival number, adds them and returns them. */
    public Patient arrive(String name, Urgency urgency) {
        Patient patient = new Patient(name, urgency, nextArrival++);
        throw new UnsupportedOperationException("TODO");
    }

    /** The next patient without removing them, or empty. */
    public Optional<Patient> next() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Removes and returns the next patient, or empty. */
    public Optional<Patient> treatNext() {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        return patients.size();
    }
}
