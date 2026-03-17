class HotelExecutor{
	public static void main(String[] args){
		Floor floor=new Floor();
		Hotel hotel=new Hotel(1,"taj",floor);
		hotel.hotelId=1;
		hotel.hotelName="taj";
		
		
		
		floor.floorId=101;
		hotel.floor=floor;
		
		hotel.getHotelDetails();
		
	}
}