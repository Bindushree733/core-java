class HotelExecutor{
	public static void main(String[] args){
		Hotel hotel=new Hotel();
		hotel.hotelId=1;
		hotel.hotelName="taj";
		
		
		Floor floor=new Floor();
		floor.floorId=101;
		hotel.floor=floor;
		
		hotel.getHotelDetails();
		
	}
}