class Shop{

	int shopId;
	String shopName;
	String category;
	String brand;
	int employees;
	double profit;

	public void getShopDetails(){

		System.out.println("The shop id is "+this.shopId);
		System.out.println("The shop name is "+this.shopName);
		System.out.println("The shop category is "+this.category);
		System.out.println("The shop brand is "+this.brand);
		System.out.println("The shop employees are "+this.employees);
		System.out.println("The shop profit is "+this.profit);

	}
}