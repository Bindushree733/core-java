class Package{

	int packageId;
	String packageName;
	String destination;
	int durationDays;
	double price;
	String transport;
	String hotelType;
	boolean guideIncluded;

	public void getPackageDetails(){

		System.out.println("Package Id: "+this.packageId);
		System.out.println("Package Name: "+this.packageName);
		System.out.println("Destination: "+this.destination);
		System.out.println("Duration Days: "+this.durationDays);
		System.out.println("Price: "+this.price);
		System.out.println("Transport: "+this.transport);
		System.out.println("Hotel Type: "+this.hotelType);
		System.out.println("Guide Included: "+this.guideIncluded);
	}
}