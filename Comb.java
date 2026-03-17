class Comb {

    int id;
    int price;
    int size;
    int teethCount;
    int stock;
    int rating;
    int quantity;
    int discount;

    double weight;
    double cost;

    String brand;
    String material;
    String color;
    String type;
    String usage;
    String country;
    String shape;
    String durability;
    String finish;
    String design;

    Comb() {
        this(1, 50, 10, 100, 200, 5, 2, 10, 0.2, 40.0, "Vega", "Plastic", "Black", "Hair Comb", "Grooming", "India", "Flat", "High", "Smooth", "Simple");
        System.out.println("Default Constructor Called");
    }

    Comb(int id, int price, int size, int teethCount, int stock, int rating, int quantity, int discount, double weight, double cost, String brand, String material, String color, String type, String usage, String country, String shape, String durability, String finish, String design) {

        this.id = id;
        this.price = price;
        this.size = size;
        this.teethCount = teethCount;
        this.stock = stock;
        this.rating = rating;
        this.quantity = quantity;
        this.discount = discount;
        this.weight = weight;
        this.cost = cost;
        this.brand = brand;
        this.material = material;
        this.color = color;
        this.type = type;
        this.usage = usage;
        this.country = country;
        this.shape = shape;
        this.durability = durability;
        this.finish = finish;
        this.design = design;

        System.out.println("Parameterized Constructor Called");
    }

    
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("Size: " + size);
        System.out.println("Teeth Count: " + teethCount);
        System.out.println("Stock: " + stock);
        System.out.println("Rating: " + rating);
        System.out.println("Quantity: " + quantity);
        System.out.println("Discount: " + discount);
        System.out.println("Weight: " + weight);
        System.out.println("Cost: " + cost);
        System.out.println("Brand: " + brand);
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Type: " + type);
        System.out.println("Usage: " + usage);
        System.out.println("Country: " + country);
        System.out.println("Shape: " + shape);
        System.out.println("Durability: " + durability);
        System.out.println("Finish: " + finish);
        System.out.println("Design: " + design);
    }
}