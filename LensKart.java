class LensKart{

	int lensKartId;
	String storeName;
	String location;
	int branches;
	String founder;
	String serviceType;
	double revenue;
	int rating;

	Frame frame;

	public void getFrameDetails(){

		System.out.println("LensKart Id: "+this.lensKartId);
		System.out.println("Store Name: "+this.storeName);
		System.out.println("Location: "+this.location);
		System.out.println("Branches: "+this.branches);
		System.out.println("Founder: "+this.founder);
		System.out.println("Service Type: "+this.serviceType);
		System.out.println("Revenue: "+this.revenue);
		System.out.println("Rating: "+this.rating);

		this.frame.getFrameDetails();

		System.out.println("------------------------------------");
	}
}