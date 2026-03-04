class MilitaryHotelExecutor{
    public static void main(String[] args){

        MilitaryHotel hotel = new MilitaryHotel();

        hotel.hotelId = 101;
        hotel.hotelName = "Shivaji Military Hotel";
        hotel.location = "Bangalore";
        hotel.isOpen = true;

        hotel.printHotelDetails();
    }
}