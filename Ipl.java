class Ipl{

	int iplId;
	String teamName;
	String homeGround;
	int trophies;
	String captain;
	String coach;
	double teamValue;
	int ranking;

	Player player;

	public void getPlayerDetails(){

		System.out.println("IPL Id: "+this.iplId);
		System.out.println("Team Name: "+this.teamName);
		System.out.println("Home Ground: "+this.homeGround);
		System.out.println("Trophies: "+this.trophies);
		System.out.println("Captain: "+this.captain);
		System.out.println("Coach: "+this.coach);
		System.out.println("Team Value: "+this.teamValue);
		System.out.println("Ranking: "+this.ranking);

		this.player.getPlayerDetails();

		System.out.println("------------------------------------");
	}
}