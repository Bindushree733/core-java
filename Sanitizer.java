class Sanitizer {

    int sanitizerId;
    String brand;
    int quantity;
    double price;

    String fragrance;
    double alcoholPercentage;
    String manufacturer;
    boolean isGelType;
    String expiryDate;

    Sanitizer(){
        System.out.println("Sanitizer Constructor Invoked");
    }

    public void printSanitizerDetails(){
        System.out.println("Sanitizer Id: " + sanitizerId);
        System.out.println("Brand: " + brand);
        System.out.println("Quantity: " + quantity + " ml");
        System.out.println("Price: " + price);
        System.out.println("Fragrance: " + fragrance);
        System.out.println("Alcohol Percentage: " + alcoholPercentage + "%");
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Gel Type: " + isGelType);
        System.out.println("Expiry Date: " + expiryDate);
    }
}

