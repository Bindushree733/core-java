class Museum{

	int museumId;
	String museumName;
	String location;
	int establishedYear;
	String founder;
	int totalArtifacts;
	double entryFee;
	int rating;

	Diamond diamond;

	public void getDiamondDetails(){

		System.out.println("Museum Id: "+this.museumId);
		System.out.println("Museum Name: "+this.museumName);
		System.out.println("Location: "+this.location);
		System.out.println("Established Year: "+this.establishedYear);
		System.out.println("Founder: "+this.founder);
		System.out.println("Total Artifacts: "+this.totalArtifacts);
		System.out.println("Entry Fee: "+this.entryFee);
		System.out.println("Rating: "+this.rating);

		this.diamond.getDiamondDetails();

		System.out.println("------------------------------------");
	}
}