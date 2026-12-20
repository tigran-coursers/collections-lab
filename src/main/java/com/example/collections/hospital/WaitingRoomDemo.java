package com.example.collections.hospital;

public class WaitingRoomDemo {

    public static void main(String[] args) {
        WaitingRoom room = new WaitingRoom();
        try {
            room.arrive("Alex", Urgency.NORMAL);
            room.arrive("Sam", Urgency.CRITICAL);
            System.out.println(room.treatNext());
        } catch (UnsupportedOperationException e) {
            System.out.println("Finish the TODO methods first.");
        }
    }
}
