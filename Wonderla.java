class Wonderla{

	int wonderlaId;
	String parkName;
	String location;
	int totalRides;
	String owner;
	String openingYear;
	double ticketPrice;
	int rating;

	LazyPool lazyPool;

	public void getLazyPoolDetails(){

		System.out.println("Wonderla Id: "+this.wonderlaId);
		System.out.println("Park Name: "+this.parkName);
		System.out.println("Location: "+this.location);
		System.out.println("Total Rides: "+this.totalRides);
		System.out.println("Owner: "+this.owner);
		System.out.println("Opening Year: "+this.openingYear);
		System.out.println("Ticket Price: "+this.ticketPrice);
		System.out.println("Rating: "+this.rating);

		this.lazyPool.getLazyPoolDetails();

		System.out.println("--------------------------------------");
	}
}