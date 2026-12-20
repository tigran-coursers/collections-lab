package com.example.collections.calendar;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("exercise")
class AppointmentCalendarTest {

    private final AppointmentCalendar calendar = new AppointmentCalendar();
    private final LocalDateTime nine = LocalDateTime.of(2030, 5, 10, 9, 0);
    private final Appointment early = new Appointment(nine, "Stand-up");
    private final Appointment middle = new Appointment(nine.plusHours(2), "Review");
    private final Appointment nextDay = new Appointment(nine.plusDays(1), "Demo");

    private void fill() {
        calendar.add(nextDay);
        calendar.add(early);
        calendar.add(middle);
    }

    @Test
    void returnsInTimeOrder() {
        fill();
        assertEquals(List.of(early, middle, nextDay), calendar.all());
    }

    @Test
    void sameTimeKeepsFirstAppointment() {
        assertTrue(calendar.add(early));
        assertFalse(calendar.add(new Appointment(nine, "Other")));
        assertEquals(List.of(early), calendar.all());
    }

    @Test
    void findsNextAtOrAfter() {
        fill();
        assertEquals(Optional.of(early), calendar.nextAtOrAfter(nine));
        assertEquals(Optional.of(middle), calendar.nextAtOrAfter(nine.plusMinutes(1)));
        assertEquals(Optional.empty(), calendar.nextAtOrAfter(nine.plusDays(2)));
    }

    @Test
    void rangeIncludesFromAndExcludesTo() {
        fill();
        assertEquals(List.of(early, middle), calendar.between(nine, nine.plusDays(1)));
        assertEquals(List.of(), calendar.between(nine, nine));
    }

    @Test
    void rejectsReversedRange() {
        assertThrows(IllegalArgumentException.class, () -> calendar.between(nine.plusHours(1), nine));
    }

    @Test
    void emptyCalendarGivesEmptyResults() {
        assertEquals(List.of(), calendar.all());
        assertEquals(Optional.empty(), calendar.nextAtOrAfter(nine));
        assertEquals(List.of(), calendar.between(nine, nine.plusDays(1)));
    }
}
