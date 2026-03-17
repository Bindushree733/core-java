class SoapHolder {

    
    int id;
    int price;
    int stock;
    int rating;
    int size;
    int quantity;
    int discount;
    int durability;

    double weight;
    double cost;

    String brand;
    String material;
    String color;
    String shape;
    String type;
    String usage;
    String country;
    String finish;
    String design;
    String quality;

    
    SoapHolder() {

        this(1,150,50,4,10,2,5,8,0.5,120.0,"Prestige",
            "Plastic","White","Rectangle","Wall Mount","Bathroom",
            "India","Matte","Modern","High");

        System.out.println("Default Constructor Called");
    }

  
    SoapHolder(int id,int price,int stock,int rating,int size,int quantity,int discount,int durability,double weight,
        double cost,String brand,String material,String color,String shape,String type,String usage,String country,String finish,
        String design,String quality) {

        this.id = id;
        this.price = price;
        this.stock = stock;
        this.rating = rating;
        this.size = size;
        this.quantity = quantity;
        this.discount = discount;
        this.durability = durability;
        this.weight = weight;
        this.cost = cost;
        this.brand = brand;
        this.material = material;
        this.color = color;
        this.shape = shape;
        this.type = type;
        this.usage = usage;
        this.country = country;
        this.finish = finish;
        this.design = design;
        this.quality = quality;

        System.out.println("Parameterized Constructor Called");
    }

   
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("Stock: " + stock);
        System.out.println("Rating: " + rating);
        System.out.println("Size: " + size);
        System.out.println("Quantity: " + quantity);
        System.out.println("Discount: " + discount);
        System.out.println("Durability: " + durability);
        System.out.println("Weight: " + weight);
        System.out.println("Cost: " + cost);
        System.out.println("Brand: " + brand);
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Shape: " + shape);
        System.out.println("Type: " + type);
        System.out.println("Usage: " + usage);
        System.out.println("Country: " + country);
        System.out.println("Finish: " + finish);
        System.out.println("Design: " + design);
        System.out.println("Quality: " + quality);
    }
}