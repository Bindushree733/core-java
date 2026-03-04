class SanitizerExecutor{
    public static void main(String[] args){

        Sanitizer sanitizer = new Sanitizer();

        sanitizer.sanitizerId = 12;
        sanitizer.brand = "Dettol";
        sanitizer.quantity = 200;
        sanitizer.price = 120;

        sanitizer.fragrance = "Lemon";
        sanitizer.alcoholPercentage = 70.0;
        sanitizer.manufacturer = "Reckitt";
        sanitizer.isGelType = true;
        sanitizer.expiryDate = "05-2027";

        sanitizer.printSanitizerDetails();
    }
}