package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class MusicPlaylistTest {


    @Test
    public void testToStringUsesName() {
        MusicPlaylist playlist = new MusicPlaylist("Sweatin To The Oldies");
        assertTrue(playlist.toString().contains("Sweatin To The Oldies"));
    }

    @Test
    public void testAddSong() {
        MusicPlaylist playlist = new MusicPlaylist("Sweatin To The Oldies");
        int startSize = playlist.getSongs().size();

        Song song = new Song("Billy Idol", "Mony Mony", 165);
        playlist.addSong(song);

        assertEquals(startSize + 1, playlist.getSongs().size());
        assertEquals(song, playlist.getSongs().get(playlist.getSongs().size() - 1));
    }

    @Test
    public void testRemoveSong() {
        MusicPlaylist playlist = new MusicPlaylist("My Jams");

        Song song = new Song("Billy Idol", "Mony Mony", 165);
        playlist.addSong(song);

        assertTrue(playlist.removeSong(new Song("Billy Idol", "Mony Mony", 165)));
        assertFalse(playlist.getSongs().contains(song));
    }

    @Test
    public void testGetArtist() {
        Song song = new Song("Billy Idol", "Mony Mony", 165);
        assertEquals("Billy Idol", song.getArtist());
    }

    @Test
    public void testGetDuration() {
        MusicPlaylist playlist = new MusicPlaylist("Empty");

        assertEquals(0, playlist.getDuration());

        playlist.addSong(new Song("Billy Idol", "Mony Mony", 165));
        playlist.addSong(new Song("George Michael", "Faith", 201));

        assertEquals(165 + 201, playlist.getDuration());
    }

    @Test
    public void testEmptyPlaylist() {
        MusicPlaylist playlist = new MusicPlaylist("Empty");

        assertTrue(playlist.getSongs().isEmpty());
        assertEquals(0, playlist.getDuration());
        assertFalse(playlist.removeSong(new Song("Nobody", "Nothing", 1)));
    }
}
