package com.example.collections.calendar;

import java.time.LocalDateTime;

public class AppointmentCalendarDemo {

    public static void main(String[] args) {
        AppointmentCalendar calendar = new AppointmentCalendar();
        LocalDateTime nine = LocalDateTime.of(2030, 5, 10, 9, 0);
        try {
            calendar.add(new Appointment(nine.plusHours(2), "Review"));
            calendar.add(new Appointment(nine, "Stand-up"));
            System.out.println(calendar.all());
        } catch (UnsupportedOperationException e) {
            System.out.println("Finish the TODO methods first.");
        }
    }
}
