class TourismAngadi{

	int tourismId;
	String agencyName;
	String location;
	String owner;
	int establishedYear;
	int totalPackages;
	String contactNumber;
	int rating;

	Package pack;

	public void getPackageDetails(){

		System.out.println("Tourism Id: "+this.tourismId);
		System.out.println("Agency Name: "+this.agencyName);
		System.out.println("Location: "+this.location);
		System.out.println("Owner: "+this.owner);
		System.out.println("Established Year: "+this.establishedYear);
		System.out.println("Total Packages: "+this.totalPackages);
		System.out.println("Contact Number: "+this.contactNumber);
		System.out.println("Rating: "+this.rating);

		this.pack.getPackageDetails();

		System.out.println("------------------------------------");
	}
}