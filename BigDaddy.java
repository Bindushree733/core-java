class BigDaddy{

	int bigDaddyId;
	String bigDaddyName;
	String location;
	int tables;
	String owner;
	String type;
	double entryFee;
	int rating;

	Casino casino;

	public void getCasinoDetails(){

		System.out.println("BigDaddy Id: "+this.bigDaddyId);
		System.out.println("BigDaddy Name: "+this.bigDaddyName);
		System.out.println("Location: "+this.location);
		System.out.println("Tables: "+this.tables);
		System.out.println("Owner: "+this.owner);
		System.out.println("Type: "+this.type);
		System.out.println("Entry Fee: "+this.entryFee);
		System.out.println("Rating: "+this.rating);

		this.casino.getCasinoDetails();

		System.out.println("------------------------------------");
	}
}