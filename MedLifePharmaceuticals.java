class MedLifePharmaceuticals {

    static String medicineName;
    static String manufacturer;
    static double price;
    static int dosageMg;
    static String expiryDate;
    static boolean isPrescriptionRequired;
    static String category;          
    static int stockQuantity;
    static String country;

    
    public static boolean validateMedicine(String mName, String manu,double pr, int dosage,String expiry, boolean prescription,
                                           String cat, int stock,String cnt) {

       
        medicineName = null;
        manufacturer = null;
        price = 0;
        dosageMg = 0;
        expiryDate = null;
        isPrescriptionRequired = false;
        category = null;
        stockQuantity = 0;
        country = null;

        boolean isValid = true;

        if (mName != null && !mName.isEmpty()) {
            medicineName = mName;
        } else {
            System.out.println("Invalid Medicine Name");
            isValid = false;
        }

        if (manu != null && !manu.isEmpty()) {
            manufacturer = manu;
        } else {
            System.out.println("Invalid Manufacturer");
            isValid = false;
        }

        if (pr > 0) {
            price = pr;
        } else {
            System.out.println("Invalid Price");
            isValid = false;
        }

        if (dosage > 0) {
            dosageMg = dosage;
        } else {
            System.out.println("Invalid Dosage");
            isValid = false;
        }

        if (expiry != null && !expiry.isEmpty()) {
            expiryDate = expiry;
        } else {
            System.out.println("Invalid Expiry Date");
            isValid = false;
        }

        isPrescriptionRequired = prescription;

        if (cat != null && !cat.isEmpty()) {
            category = cat;
        } else {
            System.out.println("Invalid Category");
            isValid = false;
        }

        if (stock >= 0) {
            stockQuantity = stock;
        } else {
            System.out.println("Invalid Stock Quantity");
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

 
    public static boolean createMedicine(String mName, String manu,
                                         double pr, int dosage,
                                         String expiry, boolean prescription,
                                         String cat, int stock,
                                         String cnt) {

        boolean result = validateMedicine(mName, manu, pr, dosage,
                                          expiry, prescription,
                                          cat, stock, cnt);

        if (result) {
            System.out.println("Medicine Created Successfully ");
        } else {
            System.out.println("Medicine Creation Failed ");
        }

        return result;
    }

   
    public static void getMedicine() {

        System.out.println("------ Medicine Details ------");
        System.out.println("Medicine Name: " + medicineName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Price: ₹" + price);
        System.out.println("Dosage: " + dosageMg + " mg");
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Prescription Required: " + isPrescriptionRequired);
        System.out.println("Category: " + category);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Country: " + country);
        System.out.println("-------------------------------\n");
    }
}