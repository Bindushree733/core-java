class Mall{

	int mallId;
	String mallName;
	String mallLocation;
	int floors;
	String ownerName;
	double revenue;

	Shop shop;

	public void getShopDetails(){

		System.out.println("The mall id is "+this.mallId);
		System.out.println("The mall name is "+this.mallName);
		System.out.println("The mall location is "+this.mallLocation);
		System.out.println("The mall floors are "+this.floors);
		System.out.println("The mall owner is "+this.ownerName);
		System.out.println("The mall revenue is "+this.revenue);

		this.shop.getShopDetails();

		System.out.println("----------------------------------------");
	}
}