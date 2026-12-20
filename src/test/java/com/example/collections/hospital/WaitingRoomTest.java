package com.example.collections.hospital;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class WaitingRoomTest {

    private final WaitingRoom room = new WaitingRoom();

    private List<String> treatAll() {
        List<String> names = new ArrayList<>();
        for (int count = room.size(); count > 0; count--) {
            names.add(room.treatNext().orElseThrow().name());
        }
        return names;
    }

    @Test
    void treatsMostUrgentFirst() {
        room.arrive("Alex", Urgency.NORMAL);
        room.arrive("Kim", Urgency.HIGH);
        room.arrive("Sam", Urgency.CRITICAL);
        assertEquals(List.of("Sam", "Kim", "Alex"), treatAll());
    }

    @Test
    void equalUrgencyUsesArrivalOrder() {
        for (String name : List.of("Zoe", "Ana", "Mia", "Ben", "Leo")) {
            room.arrive(name, Urgency.HIGH);
        }
        assertEquals(List.of("Zoe", "Ana", "Mia", "Ben", "Leo"), treatAll());
    }

    @Test
    void sameNameCanArriveTwice() {
        room.arrive("Alex", Urgency.NORMAL);
        room.arrive("Alex", Urgency.NORMAL);
        assertEquals(2, room.size());
    }

    @Test
    void nextDoesNotRemove() {
        Patient sam = room.arrive("Sam", Urgency.HIGH);
        assertEquals(Optional.of(sam), room.next());
        assertEquals(1, room.size());
    }

    @Test
    void emptyRoomGivesEmptyResults() {
        assertEquals(Optional.empty(), room.next());
        assertEquals(Optional.empty(), room.treatNext());
    }

    @Test
    void comparatorBreaksTiesByArrival() {
        PatientOrder order = new PatientOrder();
        Patient first = new Patient("A", Urgency.HIGH, 1);
        Patient later = new Patient("B", Urgency.HIGH, 2);
        Patient urgent = new Patient("C", Urgency.CRITICAL, 3);
        assertTrue(order.compare(first, later) < 0);
        assertTrue(order.compare(later, first) > 0);
        assertTrue(order.compare(urgent, first) < 0);
        assertEquals(0, order.compare(first, first));
    }
}
