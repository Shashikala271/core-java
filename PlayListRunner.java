class PlayListRunner {

    public static void main(String[] songs){

        PlayList playlist = new PlayList();

        playlist.addSongName("Shape of You");
        playlist.addSongName("Blinding Lights");
        playlist.addSongName("Believer");
        playlist.addSongName("Senorita");
        playlist.addSongName("Perfect");
        playlist.addSongName("Havana");
        playlist.addSongName("Thunder");
        playlist.addSongName("Let Me Love You");
        playlist.addSongName("Faded");
        playlist.addSongName("Closer");
        playlist.addSongName("Cheap Thrills");
        playlist.addSongName("Despacito");
        playlist.addSongName("Memories");
        playlist.addSongName("Someone Like You");
        playlist.addSongName("Bad Guy");

        playlist.getSongNameDetails();
    }
}