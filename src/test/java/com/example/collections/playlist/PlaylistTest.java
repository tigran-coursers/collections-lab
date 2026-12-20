package com.example.collections.playlist;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class PlaylistTest {

    private final Playlist playlist = new Playlist();
    private final Song river = new Song("River", "Nova");
    private final Song sunrise = new Song("Sunrise", "Kite");
    private final Song rain = new Song("Rain", "Vale");

    @Test
    void addsAtBothEnds() {
        playlist.addLast(river);
        playlist.addFirst(sunrise);
        playlist.addLast(rain);
        assertEquals(List.of(sunrise, river, rain), playlist.songs());
    }

    @Test
    void inspectsEndsWithoutRemoving() {
        playlist.addLast(river);
        playlist.addLast(rain);
        assertEquals(Optional.of(river), playlist.first());
        assertEquals(Optional.of(rain), playlist.last());
        assertEquals(2, playlist.size());
    }

    @Test
    void removesFromBothEnds() {
        playlist.addLast(sunrise);
        playlist.addLast(river);
        playlist.addLast(rain);
        assertEquals(Optional.of(sunrise), playlist.removeFirst());
        assertEquals(Optional.of(rain), playlist.removeLast());
        assertEquals(List.of(river), playlist.songs());
    }

    @Test
    void sameSongCanAppearTwice() {
        playlist.addLast(river);
        playlist.addLast(river);
        assertEquals(2, playlist.size());
    }

    @Test
    void emptyPlaylistGivesEmptyResults() {
        assertEquals(Optional.empty(), playlist.first());
        assertEquals(Optional.empty(), playlist.last());
        assertEquals(Optional.empty(), playlist.removeFirst());
        assertEquals(Optional.empty(), playlist.removeLast());
    }

    @Test
    void rejectsNullSong() {
        assertThrows(NullPointerException.class, () -> playlist.addFirst(null));
        assertThrows(NullPointerException.class, () -> playlist.addLast(null));
    }
}
