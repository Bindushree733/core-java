class Groww{

	int growwId;
	String platformName;
	String founder;
	String headquarters;
	int establishedYear;
	int totalUsers;
	double revenue;
	int rating;

	Stock stock;

	public void getStockDetails(){

		System.out.println("Groww Id: "+this.growwId);
		System.out.println("Platform Name: "+this.platformName);
		System.out.println("Founder: "+this.founder);
		System.out.println("Headquarters: "+this.headquarters);
		System.out.println("Established Year: "+this.establishedYear);
		System.out.println("Total Users: "+this.totalUsers);
		System.out.println("Revenue: "+this.revenue);
		System.out.println("Rating: "+this.rating);

		this.stock.getStockDetails();

		System.out.println("------------------------------------");
	}
}