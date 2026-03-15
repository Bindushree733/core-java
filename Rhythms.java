class Rhythms{

	int rhythmId;
	String rhythmName;
	String genre;
	String origin;
	int tempo;
	String composer;
	double duration;
	int popularity;

	MusicInstrument musicInstrument;

	public void getMusicInstrumentDetails(){

		System.out.println("Rhythm Id: "+this.rhythmId);
		System.out.println("Rhythm Name: "+this.rhythmName);
		System.out.println("Genre: "+this.genre);
		System.out.println("Origin: "+this.origin);
		System.out.println("Tempo: "+this.tempo);
		System.out.println("Composer: "+this.composer);
		System.out.println("Duration: "+this.duration);
		System.out.println("Popularity: "+this.popularity);

		this.musicInstrument.getMusicInstrumentDetails();

		System.out.println("------------------------------------");
	}
}