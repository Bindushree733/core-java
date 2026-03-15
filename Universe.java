class Universe{

	int universeId;
	String universeName;
	String galaxy;
	double ageInBillionYears;
	String discoveredBy;
	long totalStars;
	String theory;
	int rating;

	Earth earth;

	public void getEarthDetails(){

		System.out.println("Universe Id: "+this.universeId);
		System.out.println("Universe Name: "+this.universeName);
		System.out.println("Galaxy: "+this.galaxy);
		System.out.println("Age In Billion Years: "+this.ageInBillionYears);
		System.out.println("Discovered By: "+this.discoveredBy);
		System.out.println("Total Stars: "+this.totalStars);
		System.out.println("Theory: "+this.theory);
		System.out.println("Rating: "+this.rating);

		this.earth.getEarthDetails();

		System.out.println("------------------------------------");
	}
}