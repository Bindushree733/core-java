class PlayListExecutor {
    public static void main(String[] args){

        PlayList playList = new PlayList();

        playList.addSong("Shape of You");
        playList.addSong("Blinding Lights");
        playList.addSong("Believer");
        playList.addSong("Levitating");
        playList.addSong("Perfect");
        playList.addSong("Senorita");
        playList.addSong("Havana");
        playList.addSong("Closer");
        playList.addSong("Despacito");
        playList.addSong("Faded");
        playList.addSong("On My Way");
        playList.addSong("Attention");
        playList.addSong("Girls Like You");
        playList.addSong("Bad Guy");
        playList.addSong("Counting Stars");

        System.out.println("Playlist Songs:");
        playList.getSongs();
    }
}