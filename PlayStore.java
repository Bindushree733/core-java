class PlayStore{

	int playStoreId;
	String storeName;
	String developer;
	int totalApps;
	String owner;
	String platform;
	double revenue;
	int rating;

	Application application;

	public void getApplicationDetails(){

		System.out.println("PlayStore Id: "+this.playStoreId);
		System.out.println("Store Name: "+this.storeName);
		System.out.println("Developer: "+this.developer);
		System.out.println("Total Apps: "+this.totalApps);
		System.out.println("Owner: "+this.owner);
		System.out.println("Platform: "+this.platform);
		System.out.println("Revenue: "+this.revenue);
		System.out.println("Rating: "+this.rating);

		this.application.getApplicationDetails();

		System.out.println("------------------------------------");
	}
}