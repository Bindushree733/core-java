class FoodStreet {

    int stallId;
    String stallName;
    String foodType;
    String speciality;
    double price;
    String vendorName;
    boolean vegetarian;
    String famousDish;

    FoodStreet(int stallId, String stallName, String foodType,
               String speciality, double price, String vendorName,
               boolean vegetarian, String famousDish) {

        this.stallId = stallId;
        this.stallName = stallName;
        this.foodType = foodType;
        this.speciality = speciality;
        this.price = price;
        this.vendorName = vendorName;
        this.vegetarian = vegetarian;
        this.famousDish = famousDish;
    }

    public void getFoodStreetDetails() {

        System.out.println("Stall Id: " + stallId);
        System.out.println("Stall Name: " + stallName);
        System.out.println("Food Type: " + foodType);
        System.out.println("Speciality: " + speciality);
        System.out.println("Price: " + price);
        System.out.println("Vendor Name: " + vendorName);
        System.out.println("Vegetarian: " + vegetarian);
        System.out.println("Famous Dish: " + famousDish);
    }
}