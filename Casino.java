class Casino{

	int casinoId;
	String casinoName;
	String gameType;
	int machines;
	String manager;
	String country;
	double jackpot;
	int staff;

	public void getCasinoDetails(){

		System.out.println("Casino Id: "+this.casinoId);
		System.out.println("Casino Name: "+this.casinoName);
		System.out.println("Game Type: "+this.gameType);
		System.out.println("Machines: "+this.machines);
		System.out.println("Manager: "+this.manager);
		System.out.println("Country: "+this.country);
		System.out.println("Jackpot: "+this.jackpot);
		System.out.println("Staff: "+this.staff);
	}
}