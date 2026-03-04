class Dolo {

    int tabletId;
    String tabletName;
    double price;
    boolean isAvailable;

    String manufacturer;
    int dosage;
    String expiryDate;
    int quantity;
    boolean prescriptionRequired;

    Dolo(){
        System.out.println("Dolo Constructor Invoked");
    }

    public void printTabletDetails(){
        System.out.println("Tablet Id: " + tabletId);
        System.out.println("Tablet Name: " + tabletName);
        System.out.println("Price: " + price);
        System.out.println("Available: " + isAvailable);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Dosage: " + dosage + " mg");
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Quantity: " + quantity);
        System.out.println("Prescription Required: " + prescriptionRequired);
    }
}

