class Mat {

    int matId;
    String type;
    String color;
    double price;

    String brand;
    double length;
    double width;
    boolean isWaterproof;

    Mat(){
        System.out.println("Mat Constructor Invoked");
    }

    public void printMatDetails(){
        System.out.println("Mat Id: " + matId);
        System.out.println("Type: " + type);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
        System.out.println("Brand: " + brand);
        System.out.println("Length: " + length + " cm");
        System.out.println("Width: " + width + " cm");
        System.out.println("Waterproof: " + isWaterproof);
    }
}

