class Cylinder {

   
    int id;
    int price;
    int capacity;
    int weightVal;
    int stock;
    int warranty;
    int rating;
    int quantity;

    double gasWeight;
    double cost;

    String brand;
    String type;
    String color;
    String usage;
    String country;
    String material;
    String safety;
    String valveType;
    String design;
    String supplier;

  
    Cylinder() {
        System.out.println("Default Constructor Called");
    }

    
    Cylinder(int id, int price, int capacity, int weightVal, int stock, int warranty, int rating, int quantity, double gasWeight, double cost, String brand, String type, String color, String usage, String country, String material, String safety, String valveType, String design, String supplier) {

        this(); 

        this.id = id;
        this.price = price;
        this.capacity = capacity;
        this.weightVal = weightVal;
        this.stock = stock;
        this.warranty = warranty;
        this.rating = rating;
        this.quantity = quantity;
        this.gasWeight = gasWeight;
        this.cost = cost;
        this.brand = brand;
        this.type = type;
        this.color = color;
        this.usage = usage;
        this.country = country;
        this.material = material;
        this.safety = safety;
        this.valveType = valveType;
        this.design = design;
        this.supplier = supplier;

        System.out.println("Parameterized Constructor Called");
    }

   
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("Capacity: " + capacity);
        System.out.println("Weight: " + weightVal);
        System.out.println("Stock: " + stock);
        System.out.println("Warranty: " + warranty);
        System.out.println("Rating: " + rating);
        System.out.println("Quantity: " + quantity);
        System.out.println("Gas Weight: " + gasWeight);
        System.out.println("Cost: " + cost);
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Color: " + color);
        System.out.println("Usage: " + usage);
        System.out.println("Country: " + country);
        System.out.println("Material: " + material);
        System.out.println("Safety: " + safety);
        System.out.println("Valve Type: " + valveType);
        System.out.println("Design: " + design);
        System.out.println("Supplier: " + supplier);
    }
}