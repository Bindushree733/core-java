class TravelAgencyExecutor {

    public static void main(String[] args){

        TravelAgency travel = new TravelAgency();

        travel.addPlace("Manali");
        travel.addPlace("Goa");
        travel.addPlace("Ooty");
        travel.addPlace("Mysore");
        travel.addPlace("Jaipur");
        travel.addPlace("Udaipur");
        travel.addPlace("Kerala");
        travel.addPlace("Andaman Islands");
        travel.addPlace("Darjeeling");
        travel.addPlace("Shimla");
        travel.addPlace("Kashmir");
        travel.addPlace("Ladakh");
        travel.addPlace("Coorg");
        travel.addPlace("Hampi");
        travel.addPlace("Rishikesh");
        travel.addPlace("Varanasi");
        travel.addPlace("Agra");

        System.out.println("Travel Places List:");
        travel.getPlaces();

        int i = 4;
        String name = travel.getPlaceByIndex(i);
        System.out.println("the place at index " + i + " is " + name);

        String place = "Goa";
        int index = travel.getIndexByPlace(place);
        System.out.println("the index at " + place + " is " + index);

       
        boolean updated = travel.updatePlace("Goa", "Goa Beach");
        System.out.println("Place updated: " + updated);

      
        boolean deleted = travel.deletePlace("Ooty");
        System.out.println("Place deleted: " + deleted);

       
        System.out.println("Final Places List:");
        travel.getPlaces();
		
		TravelAgency agency1 = new TravelAgency();

        String placesList[] = {
            "Goa", "Manali", "Ooty", "Coorg",
            "Mysore", "Jaipur", "Delhi", "Agra",
            "Kerala", "Kashmir", "Shimla",
            "Darjeeling", "Andaman", "Ladakh",
            "Rishikesh", "Varanasi", "Udaipur"
        };

        agency1.createPlaces(placesList, 17);
        agency1.getPlaceNames();
    }
}