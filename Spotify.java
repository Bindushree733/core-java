class Spotify{
	public static void main (String[] songs){
		String songs={"Shape of You", "Kesariya", "Belageddu", "Perfect", "Tum Hi Ho"};
		
		String shapeofyou=songs[0];
		String kesariya=songs[1];
		String Belageddu=songs[2];
		String Perfect=songs[3];
		String TumHiHo=songs[4];
		
		int size=songs.length;
		
		System.out.println("the no of songs available are"+size);
		System.out.println("the songs available are");
		System.out.println(shapeofyou," ",kesariya," ",Belageddu," ",Perfect," ",Tum Hi Ho);
	}
}