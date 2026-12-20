package com.example.collections.hospital;

import java.util.Comparator;

/** Most urgent first. Same urgency: earlier arrival first. */
public class PatientOrder implements Comparator<Patient> {

    @Override
    public int compare(Patient first, Patient second) {
        throw new UnsupportedOperationException("TODO");
    }
}
