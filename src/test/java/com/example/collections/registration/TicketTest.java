package com.example.collections.registration;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class TicketTest {

    private final Ticket ticket = new Ticket("JAVA", 7, "Ana");
    private final Ticket sameSeat = new Ticket("JAVA", 7, "Ben");

    @Test
    void equalByEventAndSeat() {
        assertEquals(ticket, sameSeat);
        assertEquals(ticket.hashCode(), sameSeat.hashCode());
    }

    @Test
    void differentSeatOrEventIsNotEqual() {
        assertNotEquals(ticket, new Ticket("JAVA", 8, "Ana"));
        assertNotEquals(ticket, new Ticket("SQL", 7, "Ana"));
        assertNotEquals(ticket, "JAVA 7");
        assertNotEquals(ticket, null);
    }

    @Test
    void setDetectsDuplicate() {
        Set<Ticket> tickets = new HashSet<>();
        assertTrue(tickets.add(ticket));
        assertFalse(tickets.add(sameSeat));
        assertTrue(tickets.contains(new Ticket("JAVA", 7, "Kim")));
    }
}
