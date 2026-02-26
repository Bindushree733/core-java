class Hotel {

   
    static String foodName;
    static String hotelName;
    static double price;
    static String foodType;  
    static int quantity;

   
    public static boolean validateFood(String fName, String hName,double pr, String type, int qty) {

      
        foodName = null;
        hotelName = null;
        price = 0;
        foodType = null;
        quantity = 0;

        boolean isValid = true;

        if (fName != null && !fName.isEmpty()) {
            foodName = fName;
        } else {
            System.out.println("Invalid Food Name");
            isValid = false;
        }

        if (hName != null && !hName.isEmpty()) {
            hotelName = hName;
        } else {
            System.out.println("Invalid Hotel Name");
            isValid = false;
        }

        if (pr > 0) {
            price = pr;
        } else {
            System.out.println("Invalid Price");
            isValid = false;
        }

        if (type != null && !type.isEmpty()) {
            foodType = type;
        } else {
            System.out.println("Invalid Food Type");
            isValid = false;
        }

        if (qty > 0) {
            quantity = qty;
        } else {
            System.out.println("Invalid Quantity");
            isValid = false;
        }

        return isValid;
    }

    
    public static boolean createFood(String fName, String hName,
                                     double pr, String type, int qty) {

        boolean result = validateFood(fName, hName, pr, type, qty);

        if (result) {
            System.out.println("Food Order Created Successfully ");
        } else {
            System.out.println("Food Order Failed ");
        }

        return result;
    }

  
    public static void getFoodDetails() {

        System.out.println("------ Food Details ------");
        System.out.println("Food Name: " + foodName);
        System.out.println("Hotel Name: " + hotelName);
        System.out.println("Price: ₹" + price);
        System.out.println("Food Type: " + foodType);
        System.out.println("Quantity: " + quantity);
        System.out.println("---------------------------\n");
    }
}