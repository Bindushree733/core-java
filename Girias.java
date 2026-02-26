class Girias {

 
    static String brand;
    static String model;
    static double capacity;          
    static double price;
    static int warrantyYears;
    static boolean isFrontLoad;
    static String color;
    static int rpm;              
    static String energyRating;
    static boolean hasHeater;

    
    public static boolean validateWashingMachine(String b, String m,double cap, double pr,int warranty, boolean frontLoad,
                                                 String col, int spin,String rating, boolean heater) {

      
        brand = null;
        model = null;
        capacity = 0;
        price = 0;
        warrantyYears = 0;
        isFrontLoad = false;
        color = null;
        rpm = 0;
        energyRating = null;
        hasHeater = false;

        boolean isValid = true;

        if (b != null && !b.isEmpty()) {
            brand = b;
        } else {
            System.out.println("Invalid Brand");
            isValid = false;
        }

        if (m != null && !m.isEmpty()) {
            model = m;
        } else {
            System.out.println("Invalid Model");
            isValid = false;
        }

        if (cap > 0) {
            capacity = cap;
        } else {
            System.out.println("Invalid Capacity");
            isValid = false;
        }

        if (pr > 0) {
            price = pr;
        } else {
            System.out.println("Invalid Price");
            isValid = false;
        }

        if (warranty >= 0) {
            warrantyYears = warranty;
        } else {
            System.out.println("Invalid Warranty");
            isValid = false;
        }

        isFrontLoad = frontLoad;

        if (col != null && !col.isEmpty()) {
            color = col;
        } else {
            System.out.println("Invalid Color");
            isValid = false;
        }

        if (spin > 0) {
            rpm = spin;
        } else {
            System.out.println("Invalid RPM");
            isValid = false;
        }

        if (rating != null && !rating.isEmpty()) {
            energyRating = rating;
        } else {
            System.out.println("Invalid Energy Rating");
            isValid = false;
        }

        hasHeater = heater;

        return isValid;
    }

  
    public static boolean createWashingMachine(String b, String m,
                                               double cap, double pr,
                                               int warranty, boolean frontLoad,
                                               String col, int spin,
                                               String rating, boolean heater) {

        boolean result = validateWashingMachine(b, m, cap, pr,
                                                warranty, frontLoad,
                                                col, spin, rating, heater);

        if (result) {
            System.out.println("Washing Machine Added in Girias ");
        } else {
            System.out.println("Washing Machine Creation Failed ");
        }

        return result;
    }

  
    public static void getWashingMachineDetails() {

        System.out.println("------ Washing Machine Details ------");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity + " Kg");
        System.out.println("Price: ₹" + price);
        System.out.println("Warranty: " + warrantyYears + " Years");
        System.out.println("Front Load: " + isFrontLoad);
        System.out.println("Color: " + color);
        System.out.println("RPM: " + rpm);
        System.out.println("Energy Rating: " + energyRating);
        System.out.println("Heater Available: " + hasHeater);
        System.out.println("--------------------------------------\n");
    }
}