class VVPuram{

	int areaId;
	String areaName;
	String city;
	String famousFor;
	int totalStalls;
	String openingTime;
	String closingTime;
	int rating;

	FoodStreet foodStreet;

	public void getFoodStreetDetails(){

		System.out.println("Area Id: "+this.areaId);
		System.out.println("Area Name: "+this.areaName);
		System.out.println("City: "+this.city);
		System.out.println("Famous For: "+this.famousFor);
		System.out.println("Total Stalls: "+this.totalStalls);
		System.out.println("Opening Time: "+this.openingTime);
		System.out.println("Closing Time: "+this.closingTime);
		System.out.println("Rating: "+this.rating);

		this.foodStreet.getFoodStreetDetails();

		System.out.println("------------------------------------");
	}
}