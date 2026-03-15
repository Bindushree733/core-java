class FoodStreet{

	int stallId;
	String stallName;
	String foodType;
	String speciality;
	double price;
	String vendorName;
	boolean vegetarian;
	String famousDish;

	public void getFoodStreetDetails(){

		System.out.println("Stall Id: "+this.stallId);
		System.out.println("Stall Name: "+this.stallName);
		System.out.println("Food Type: "+this.foodType);
		System.out.println("Speciality: "+this.speciality);
		System.out.println("Price: "+this.price);
		System.out.println("Vendor Name: "+this.vendorName);
		System.out.println("Vegetarian: "+this.vegetarian);
		System.out.println("Famous Dish: "+this.famousDish);
	}
}