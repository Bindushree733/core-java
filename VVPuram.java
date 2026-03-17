class VVPuram {

    int areaId;
    String areaName;
    String city;
    String famousFor;
    int totalStalls;
    String openingTime;
    String closingTime;
    int rating;

    FoodStreet foodStreet;

    VVPuram(int areaId, String areaName, String city, String famousFor,
            int totalStalls, String openingTime, String closingTime,
            int rating, FoodStreet foodStreet) {

        this.areaId = areaId;
        this.areaName = areaName;
        this.city = city;
        this.famousFor = famousFor;
        this.totalStalls = totalStalls;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.rating = rating;
        this.foodStreet = foodStreet;
    }

    public void getFoodStreetDetails() {

        System.out.println("Area Id: " + areaId);
        System.out.println("Area Name: " + areaName);
        System.out.println("City: " + city);
        System.out.println("Famous For: " + famousFor);
        System.out.println("Total Stalls: " + totalStalls);
        System.out.println("Opening Time: " + openingTime);
        System.out.println("Closing Time: " + closingTime);
        System.out.println("Rating: " + rating);

        foodStreet.getFoodStreetDetails();

        System.out.println("------------------------------------");
    }
}