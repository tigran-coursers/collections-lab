package com.example.collections.undo;

import java.util.Optional;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class UndoHistoryTest {

    private final UndoHistory history = new UndoHistory();

    @Test
    void undoesLatestFirst() {
        history.save("type");
        history.save("bold");
        history.save("delete");
        assertEquals(Optional.of("delete"), history.undo());
        assertEquals(Optional.of("bold"), history.undo());
        assertEquals(Optional.of("type"), history.undo());
        assertEquals(Optional.empty(), history.undo());
    }

    @Test
    void latestDoesNotRemove() {
        history.save("type");
        assertEquals(Optional.of("type"), history.latest());
        assertEquals(1, history.size());
    }

    @Test
    void keepsRepeatedActions() {
        history.save("type");
        history.save("type");
        assertEquals(2, history.size());
    }

    @Test
    void emptyHistoryGivesEmptyResults() {
        assertEquals(Optional.empty(), history.latest());
        assertEquals(Optional.empty(), history.undo());
    }

    @Test
    void rejectsBlankAction() {
        assertThrows(IllegalArgumentException.class, () -> history.save(null));
        assertThrows(IllegalArgumentException.class, () -> history.save("  "));
    }
}
