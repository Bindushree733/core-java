class Rhythms {

    int rhythmId;
    String rhythmName;
    String genre;
    String origin;
    int tempo;
    String composer;
    double duration;
    int popularity;

    MusicInstrument musicInstrument;

    Rhythms(int rhythmId, String rhythmName, String genre,
            String origin, int tempo, String composer,
            double duration, int popularity,
            MusicInstrument musicInstrument) {

        this.rhythmId = rhythmId;
        this.rhythmName = rhythmName;
        this.genre = genre;
        this.origin = origin;
        this.tempo = tempo;
        this.composer = composer;
        this.duration = duration;
        this.popularity = popularity;
        this.musicInstrument = musicInstrument;
    }

    public void getMusicInstrumentDetails() {

        System.out.println("Rhythm Id: " + rhythmId);
        System.out.println("Rhythm Name: " + rhythmName);
        System.out.println("Genre: " + genre);
        System.out.println("Origin: " + origin);
        System.out.println("Tempo: " + tempo);
        System.out.println("Composer: " + composer);
        System.out.println("Duration: " + duration);
        System.out.println("Popularity: " + popularity);

        musicInstrument.getMusicInstrumentDetails();

        System.out.println("------------------------------------");
    }
}