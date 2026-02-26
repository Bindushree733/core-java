class Camera {

    static String brand;
    static String model;
    static double price;
    static int megapixel;
    static String lensType;
    static boolean wifi;
    static boolean bluetooth;
    static String color;
    static double weight;
    static String batteryType;

    public static boolean createCamera(String b, String m, double p, int mp,
                                       String lens, boolean w, boolean bt,
                                       String c, double wt, String battery) {

       
        brand = null;
        model = null;
        price = 0;
        megapixel = 0;
        lensType = null;
        wifi = false;
        bluetooth = false;
        color = null;
        weight = 0;
        batteryType = null;

        boolean isCreated = false;

        if (b != null && !b.isEmpty()) {
            brand = b;
        } else {
            System.out.println("Invalid Brand");
        }

        if (m != null && !m.isEmpty()) {
            model = m;
        } else {
            System.out.println("Invalid Model");
        }

        if (p > 0) {
            price = p;
        } else {
            System.out.println("Invalid Price");
        }

        if (mp > 0) {
            megapixel = mp;
        } else {
            System.out.println("Invalid Megapixel");
        }

        if (lens != null && !lens.isEmpty()) {
            lensType = lens;
        }

        wifi = w;
        bluetooth = bt;

        if (c != null && !c.isEmpty()) {
            color = c;
        }

        if (wt > 0) {
            weight = wt;
        }

        if (battery != null && !battery.isEmpty()) {
            batteryType = battery;
        }

        if (brand != null && model != null && price > 0 && megapixel > 0) {
            isCreated = true;
            System.out.println("Camera Created Successfully ");
        } else {
            System.out.println("Camera Creation Failed ");
        }

        return isCreated;
    }

    public static void getCameraDetails() {
        System.out.println("----- Camera Details -----");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Megapixel: " + megapixel);
        System.out.println("Lens Type: " + lensType);
        System.out.println("WiFi: " + wifi);
        System.out.println("Bluetooth: " + bluetooth);
        System.out.println("Color: " + color);
        System.out.println("Weight: " + weight);
        System.out.println("Battery Type: " + batteryType);
        System.out.println("--------------------------\n");
    }
}