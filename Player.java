class Player{

	int playerId;
	String playerName;
	String role;
	String nationality;
	int jerseyNumber;
	int matches;
	int runs;
	double strikeRate;

	public void getPlayerDetails(){

		System.out.println("Player Id: "+this.playerId);
		System.out.println("Player Name: "+this.playerName);
		System.out.println("Role: "+this.role);
		System.out.println("Nationality: "+this.nationality);
		System.out.println("Jersey Number: "+this.jerseyNumber);
		System.out.println("Matches: "+this.matches);
		System.out.println("Runs: "+this.runs);
		System.out.println("Strike Rate: "+this.strikeRate);
	}
}