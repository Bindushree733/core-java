class Pillow {

    int pillowId;
    String brand;
    String color;
    double price;

    Pillow(){
        System.out.println("Pillow Constructor Invoked");
    }

    public void printPillowDetails(){
        System.out.println("Pillow Id: " + pillowId);
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
    }
}

