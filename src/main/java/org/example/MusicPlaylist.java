package org.example;

import java.util.ArrayList;
import java.util.List;

public class MusicPlaylist {

    private final String playlistName;
    private final List<Song> songs;

    public MusicPlaylist(String playlistName) {
        this.playlistName = playlistName;
        this.songs = new ArrayList<>();
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public boolean removeSong(Song song) {
        return songs.remove(song);
    }

    public List<Song> getSongs() {
        return songs;
    }

    public String getPlaylistName() {
        return playlistName;
    }

    public int getDuration() {
        int total = 0;
        for (Song song : songs) {
            total += song.getDurationSecs();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Playlist: " + getPlaylistName()
                + " " + songs.size()
                + " " + getDuration() + " ";
    }
}

