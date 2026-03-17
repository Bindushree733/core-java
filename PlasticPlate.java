class PlasticPlate {

    
    int id;
    int price;
    int quantity;
    int size;
    int stock;
    int rating;
    int packSize;
    int discount;

    double weight;
    double cost;

    String brand;
    String material;
    String color;
    String shape;
    String usage;
    String country;
    String type;
    String durability;
    String design;
    String finish;

   
    PlasticPlate() {
        System.out.println("Default Constructor Called");
    }

 
    PlasticPlate(int id, int price, int quantity, int size, int stock, int rating, int packSize, int discount, double weight, double cost, String brand, String material, String color, String shape, String usage, String country, String type, String durability, String design, String finish) {

        this(); 

        this.id = id;
        this.price = price;
        this.quantity = quantity;
        this.size = size;
        this.stock = stock;
        this.rating = rating;
        this.packSize = packSize;
        this.discount = discount;
        this.weight = weight;
        this.cost = cost;
        this.brand = brand;
        this.material = material;
        this.color = color;
        this.shape = shape;
        this.usage = usage;
        this.country = country;
        this.type = type;
        this.durability = durability;
        this.design = design;
        this.finish = finish;

        System.out.println("Parameterized Constructor Called");
    }

   
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Size: " + size);
        System.out.println("Stock: " + stock);
        System.out.println("Rating: " + rating);
        System.out.println("Pack Size: " + packSize);
        System.out.println("Discount: " + discount);
        System.out.println("Weight: " + weight);
        System.out.println("Cost: " + cost);
        System.out.println("Brand: " + brand);
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Shape: " + shape);
        System.out.println("Usage: " + usage);
        System.out.println("Country: " + country);
        System.out.println("Type: " + type);
        System.out.println("Durability: " + durability);
        System.out.println("Design: " + design);
        System.out.println("Finish: " + finish);
    }
}