class RhythmsExecutor {

    public static void main(String[] args) {

        Rhythms r1 = new Rhythms(1, "Classical Beat", "Classical", "India", 90, "Ravi Shankar", 5.5, 9,
                new MusicInstrument(101, "Tabla", "Percussion", "Wood", "India", 5, 15000, false));

        Rhythms r2 = new Rhythms(2, "Rock Beat", "Rock", "USA", 120, "John Lennon", 4.0, 10,
                new MusicInstrument(102, "Drums", "Percussion", "Metal", "USA", 20, 50000, false));

        Rhythms r3 = new Rhythms(3, "Jazz Flow", "Jazz", "USA", 100, "Miles Davis", 6.2, 8,
                new MusicInstrument(103, "Saxophone", "Wind", "Brass", "France", 6, 30000, false));

        Rhythms r4 = new Rhythms(4, "Pop Groove", "Pop", "UK", 110, "Ed Sheeran", 3.8, 9,
                new MusicInstrument(104, "Keyboard", "Electronic", "Plastic", "Japan", 8, 25000, true));

        Rhythms r5 = new Rhythms(5, "Folk Rhythm", "Folk", "India", 95, "Traditional", 4.5, 7,
                new MusicInstrument(105, "Flute", "Wind", "Bamboo", "India", 1, 5000, false));

        r1.getMusicInstrumentDetails();
        r2.getMusicInstrumentDetails();
        r3.getMusicInstrumentDetails();
        r4.getMusicInstrumentDetails();
        r5.getMusicInstrumentDetails();
    }
}