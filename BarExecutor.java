class BarExecutor{
    public static void main(String[] args){

        Bar bar = new Bar();

        bar.barId = 1;
        bar.barName = "Sky Lounge";
        bar.location = "Mysore";
        bar.isOpen = true;
        bar.seatingCapacity = 120;
        bar.entryFee = 500.00;
        bar.openingTime = "6:00 PM";
        bar.closingTime = "12:00 AM";
        bar.ownerName = "Ramesh";
        bar.hasDanceFloor = true;

        bar.printBarDetails();
    }
}