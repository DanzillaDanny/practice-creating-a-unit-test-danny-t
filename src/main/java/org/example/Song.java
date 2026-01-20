package org.example;

import java.util.Objects;

public class Song {
    private final String artist;
    private final String name;
    private final int durationSecs;

    public Song(String artist, String name, int durationSecs) {
        this.artist = artist;
        this.durationSecs = durationSecs;
        this.name = name;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSecs() {
        return durationSecs;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Song)) return false;
        Song other = (Song) o;
        return durationSecs == other.durationSecs
                && java.util.Objects.equals(artist, other.artist)
                && java.util.Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(artist, name, durationSecs);
    }
}
