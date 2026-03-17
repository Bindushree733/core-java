class BedSheet {

   
    int id;
    int price;
    int size;
    int threadCount;
    int stock;
    int rating;
    int quantity;
    int discount;

    double weight;
    double cost;

    String brand;
    String material;
    String color;
    String pattern;
    String usage;
    String country;
    String design;
    String softness;
    String durability;
    String type;

   
    BedSheet() {
        System.out.println("Default Constructor Called");
    }

    
    BedSheet(int id, int price, int size, int threadCount, int stock, int rating, int quantity, int discount, double weight, double cost, String brand, String material, String color, String pattern, String usage, String country, String design, String softness, String durability, String type) {

        this(); 

        this.id = id;
        this.price = price;
        this.size = size;
        this.threadCount = threadCount;
        this.stock = stock;
        this.rating = rating;
        this.quantity = quantity;
        this.discount = discount;
        this.weight = weight;
        this.cost = cost;
        this.brand = brand;
        this.material = material;
        this.color = color;
        this.pattern = pattern;
        this.usage = usage;
        this.country = country;
        this.design = design;
        this.softness = softness;
        this.durability = durability;
        this.type = type;

        System.out.println("Parameterized Constructor Called");
    }

    
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("Size: " + size);
        System.out.println("Thread Count: " + threadCount);
        System.out.println("Stock: " + stock);
        System.out.println("Rating: " + rating);
        System.out.println("Quantity: " + quantity);
        System.out.println("Discount: " + discount);
        System.out.println("Weight: " + weight);
        System.out.println("Cost: " + cost);
        System.out.println("Brand: " + brand);
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Pattern: " + pattern);
        System.out.println("Usage: " + usage);
        System.out.println("Country: " + country);
        System.out.println("Design: " + design);
        System.out.println("Softness: " + softness);
        System.out.println("Durability: " + durability);
        System.out.println("Type: " + type);
    }
}