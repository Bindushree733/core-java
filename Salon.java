class Salon{

	int salonId;
	String salonName;
	String location;
	String ownerName;
	int establishedYear;
	int totalStaff;
	String openingTime;
	int rating;

	Service service;

	public void getServiceDetails(){

		System.out.println("Salon Id: "+this.salonId);
		System.out.println("Salon Name: "+this.salonName);
		System.out.println("Location: "+this.location);
		System.out.println("Owner Name: "+this.ownerName);
		System.out.println("Established Year: "+this.establishedYear);
		System.out.println("Total Staff: "+this.totalStaff);
		System.out.println("Opening Time: "+this.openingTime);
		System.out.println("Rating: "+this.rating);

		this.service.getServiceDetails();

		System.out.println("------------------------------------");
	}
}