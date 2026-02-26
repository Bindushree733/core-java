class Forever24 {

   
    static String brandName;
    static String clothType;
    static String size;
    static String color;
    static double price;
    static String material;
    static String gender;
    static boolean isAvailable;
    static int stockQuantity;
    static double discount;
    static String season;
    static String country;


    public static boolean validateCloth(String bName, String cType, String sz,String col, double pr, String mat,
                                        String gen, boolean available,int stock, double disc,String sea, String cnt) {

       
        brandName = null;
        clothType = null;
        size = null;
        color = null;
        price = 0;
        material = null;
        gender = null;
        isAvailable = false;
        stockQuantity = 0;
        discount = 0;
        season = null;
        country = null;

        boolean isValid = true;

        if (bName != null && !bName.isEmpty()) {
            brandName = bName;
        } else {
            System.out.println("Invalid Brand Name");
            isValid = false;
        }

        if (cType != null && !cType.isEmpty()) {
            clothType = cType;
        } else {
            System.out.println("Invalid Cloth Type");
            isValid = false;
        }

        if (sz != null && !sz.isEmpty()) {
            size = sz;
        } else {
            System.out.println("Invalid Size");
            isValid = false;
        }

        if (col != null && !col.isEmpty()) {
            color = col;
        } else {
            System.out.println("Invalid Color");
            isValid = false;
        }

        if (pr > 0) {
            price = pr;
        } else {
            System.out.println("Invalid Price");
            isValid = false;
        }

        if (mat != null && !mat.isEmpty()) {
            material = mat;
        } else {
            System.out.println("Invalid Material");
            isValid = false;
        }

        if (gen != null && !gen.isEmpty()) {
            gender = gen;
        } else {
            System.out.println("Invalid Gender");
            isValid = false;
        }

        isAvailable = available;

        if (stock >= 0) {
            stockQuantity = stock;
        } else {
            System.out.println("Invalid Stock");
            isValid = false;
        }

        if (disc >= 0) {
            discount = disc;
        } else {
            System.out.println("Invalid Discount");
            isValid = false;
        }

        if (sea != null && !sea.isEmpty()) {
            season = sea;
        } else {
            System.out.println("Invalid Season");
            isValid = false;
        }

        if (cnt != null && !cnt.isEmpty()) {
            country = cnt;
        } else {
            System.out.println("Invalid Country");
            isValid = false;
        }

        return isValid;
    }

   
    public static boolean createCloth(String bName, String cType, String sz,
                                      String col, double pr, String mat,
                                      String gen, boolean available,
                                      int stock, double disc,
                                      String sea, String cnt) {

        boolean result = validateCloth(bName, cType, sz, col, pr, mat,
                                       gen, available, stock, disc,
                                       sea, cnt);

        if (result) {
            System.out.println("Cloth Added Successfully ");
        } else {
            System.out.println("Cloth Creation Failed ");
        }

        return result;
    }

    // 🔹 Fetch Method
    public static void getCloth() {

        System.out.println("------ Cloth Details ------");
        System.out.println("Brand: " + brandName);
        System.out.println("Type: " + clothType);
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
        System.out.println("Price: ₹" + price);
        System.out.println("Material: " + material);
        System.out.println("Gender: " + gender);
        System.out.println("Available: " + isAvailable);
        System.out.println("Stock: " + stockQuantity);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Season: " + season);
        System.out.println("Country: " + country);
        System.out.println("----------------------------\n");
    }
}