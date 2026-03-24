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
    }
}