package com.example.collections.playlist;

public class PlaylistDemo {

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        try {
            playlist.addLast(new Song("River", "Nova"));
            playlist.addFirst(new Song("Sunrise", "Kite"));
            System.out.println(playlist.songs());
        } catch (UnsupportedOperationException e) {
            System.out.println("Finish the TODO methods first.");
        }
    }
}
