class LionDates {

    
    int id;
    int price;
    int quantity;
    int rating;
    int stock;
    int expiryYear;
    int batchNo;
    int discount;

    double weight;
    double cost;

    String brand;
    String type;
    String color;
    String taste;
    String usage;
    String country;
    String packType;
    String quality;
    String origin;
    String variety;

    
    LionDates() {
        this(1, 250, 2, 5, 100, 2027, 101, 10, 1.0, 300.0, "Lion", "Dry Fruit", "Brown", "Sweet", "Eating", "India", "Box", "Premium", "Middle East", "Seedless");
        System.out.println("Default Constructor Called");
    }

  
    LionDates(int id, int price, int quantity, int rating, int stock, int expiryYear, int batchNo, int discount, double weight, double cost, String brand, String type, String color, String taste, String usage, String country, String packType, String quality, String origin, String variety) {

        this.id = id;
        this.price = price;
        this.quantity = quantity;
        this.rating = rating;
        this.stock = stock;
        this.expiryYear = expiryYear;
        this.batchNo = batchNo;
        this.discount = discount;
        this.weight = weight;
        this.cost = cost;
        this.brand = brand;
        this.type = type;
        this.color = color;
        this.taste = taste;
        this.usage = usage;
        this.country = country;
        this.packType = packType;
        this.quality = quality;
        this.origin = origin;
        this.variety = variety;

        System.out.println("Parameterized Constructor Called");
    }

 
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Rating: " + rating);
        System.out.println("Stock: " + stock);
        System.out.println("Expiry Year: " + expiryYear);
        System.out.println("Batch No: " + batchNo);
        System.out.println("Discount: " + discount);
        System.out.println("Weight: " + weight);
        System.out.println("Cost: " + cost);
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Color: " + color);
        System.out.println("Taste: " + taste);
        System.out.println("Usage: " + usage);
        System.out.println("Country: " + country);
        System.out.println("Pack Type: " + packType);
        System.out.println("Quality: " + quality);
        System.out.println("Origin: " + origin);
        System.out.println("Variety: " + variety);
    }
}