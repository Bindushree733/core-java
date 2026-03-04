class Bar {

    int barId;
    String barName;
    String location;
    boolean isOpen;
    int seatingCapacity;
    double entryFee;
    String openingTime;
    String closingTime;
    String ownerName;
    boolean hasDanceFloor;

    Bar(){
        System.out.println("Bar Constructor Invoked");
    }

    public void printBarDetails(){
        System.out.println("Bar Id: " + barId);
        System.out.println("Bar Name: " + barName);
        System.out.println("Location: " + location);
        System.out.println("Is Open: " + isOpen);
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Entry Fee: " + entryFee);
        System.out.println("Opening Time: " + openingTime);
        System.out.println("Closing Time: " + closingTime);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Dance Floor Available: " + hasDanceFloor);
    }
}

