class MilitaryHotel {

    int hotelId;
    String hotelName;
    String location;
    boolean isOpen;

    MilitaryHotel(){
        System.out.println("MilitaryHotel Constructor Invoked");
    }

    public void printHotelDetails(){
        System.out.println("Hotel Id: " + hotelId);
        System.out.println("Hotel Name: " + hotelName);
        System.out.println("Location: " + location);
        System.out.println("Is Open: " + isOpen);
    }
}

