package com.example.collections.support;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class SupportDeskTest {

    private final SupportDesk desk = new SupportDesk();
    private final SupportRequest first = new SupportRequest(1, "Ana", "Login");
    private final SupportRequest second = new SupportRequest(2, "Ben", "Invoice");

    @Test
    void processesInArrivalOrder() {
        desk.add(first);
        desk.add(second);
        assertEquals(Optional.of(first), desk.process());
        assertEquals(Optional.of(second), desk.process());
        assertEquals(Optional.empty(), desk.process());
    }

    @Test
    void nextDoesNotRemove() {
        desk.add(first);
        assertEquals(Optional.of(first), desk.next());
        assertEquals(List.of(first), desk.waiting());
    }

    @Test
    void sameRequestCanWaitTwice() {
        desk.add(first);
        desk.add(first);
        assertEquals(List.of(first, first), desk.waiting());
    }

    @Test
    void emptyQueueGivesEmptyResults() {
        assertEquals(Optional.empty(), desk.next());
        assertEquals(Optional.empty(), desk.process());
    }
}
