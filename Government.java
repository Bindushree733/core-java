class Government{

	int governmentId;
	String country;
	String leader;
	String party;
	int establishedYear;
	String capital;
	int totalStates;
	int rating;

	Policy policy;

	public void getPolicyDetails(){

		System.out.println("Government Id: "+this.governmentId);
		System.out.println("Country: "+this.country);
		System.out.println("Leader: "+this.leader);
		System.out.println("Party: "+this.party);
		System.out.println("Established Year: "+this.establishedYear);
		System.out.println("Capital: "+this.capital);
		System.out.println("Total States: "+this.totalStates);
		System.out.println("Rating: "+this.rating);

		this.policy.getPolicyDetails();

		System.out.println("------------------------------------");
	}
}