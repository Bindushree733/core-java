class Formula1{

	int raceId;
	String raceName;
	String location;
	int laps;
	String sponsor;
	double prizeMoney;

	Franchise franchise;

	public void getFranchiseDetails(){

		System.out.println("The race id is "+this.raceId);
		System.out.println("The race name is "+this.raceName);
		System.out.println("The race location is "+this.location);
		System.out.println("The race laps are "+this.laps);
		System.out.println("The race sponsor is "+this.sponsor);
		System.out.println("The prize money is "+this.prizeMoney);

		this.franchise.getFranchiseDetails();

		System.out.println("------------------------------------");
	}
}