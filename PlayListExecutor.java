class PlayListExecutor {

    public static void main(String[] args){

        PlayList playList = new PlayList();

        playList.addSong("Counting Stars");
        playList.addSong("Despacito");
        playList.addSong("Havana");
        playList.addSong("Perfect");
        playList.addSong("Shape of You");
        playList.addSong("Blinding Lights");
        playList.addSong("Believer");
        playList.addSong("Levitating");
        playList.addSong("Senorita");
        playList.addSong("Attention");
        playList.addSong("Closer");
        playList.addSong("Bad Guy");
        playList.addSong("Faded");
        playList.addSong("On My Way");
        playList.addSong("Girls Like You");

        System.out.println("Playlist Songs:");
        playList.getSongs();

        int i = 5;
        String name = playList.getSongByIndex(i);
        System.out.println("the song at index " + i + " is " + name);

        String song = "Believer";
        int index = playList.getIndexBySong(song);
        System.out.println("the index at " + song + " is " + index);

       
        boolean updated = playList.updateSong("Believer", "Believer Remix");
        System.out.println("Song updated: " + updated);

     
        boolean deleted = playList.deleteSong("Despacito");
        System.out.println("Song deleted: " + deleted);

        
        System.out.println("Final Song List:");
        playList.getSongs();
		
		
        PlayList playList1 = new PlayList();

        String songs[] = {
            "ShapeOfYou", "BlindingLights", "Perfect", "Believer",
            "Senorita", "Levitating", "Stay", "Closer",
            "Havana", "Faded", "CheapThrills", "CountingStars",
            "OnMyWay", "Despacito", "Memories"
        };

        playList1.createSongNames(songs, 15);
        playList1.getSongNames();
    }
}