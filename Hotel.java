class Hotel{
	int hotelId;
	String hotelName;
	Floor floor;


public void getHotelDetails(){
	System.out.println("The hotel details are-------");
	System.out.println("the hotal Id is"+this.hotelId);
	System.out.println("the hotel name is"+this.hotelName);
	this.floor.getFloorDetails();
	
}

}