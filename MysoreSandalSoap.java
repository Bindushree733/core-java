class MysoreSandalSoap {

    int soapId;
    String brand;
    double price;
    String fragrance;
	double weight;
    String manufacturer;
    boolean isNatural;
    String color;
    int quantity;

    MysoreSandalSoap(){
        System.out.println("MysoreSandalSoap Constructor Invoked");
    }

    public void printSoapDetails(){
        System.out.println("Soap Id: " + soapId);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Fragrance: " + fragrance);
        System.out.println("Weight: " + weight + " grams");
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Is Natural: " + isNatural);
        System.out.println("Color: " + color);
        System.out.println("Quantity: " + quantity);
    }
}

