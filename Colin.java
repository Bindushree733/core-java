class Colin {

    int productId;
    String brand;
    double price;
    boolean isAvailable;
    int quantity;
    String fragrance;
    double bottleSize;

    Colin(){
        System.out.println("Colin Constructor Invoked");
    }

    public void printColinDetails(){
        System.out.println("Product Id: " + productId);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Available: " + isAvailable);
        System.out.println("Quantity: " + quantity);
        System.out.println("Fragrance: " + fragrance);
        System.out.println("Bottle Size: " + bottleSize + " ml");
    }
}

