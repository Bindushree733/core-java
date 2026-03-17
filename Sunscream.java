class Sunscream {

    
    int id;
    int price;
    int spf;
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
    String usage;
    String country;
    String skinType;
    String protection;
    String texture;
    String fragrance;
    String packType;

   
    Sunscream() {
        System.out.println("Default Constructor Called");
    }


    Sunscream(int id, int price, int spf, int rating, int stock, int expiryYear, int batchNo, int discount, double weight, double cost, String brand, String type, String color, String usage, String country, String skinType, String protection, String texture, String fragrance, String packType) {

        this(); 

        this.id = id;
        this.price = price;
        this.spf = spf;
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
        this.usage = usage;
        this.country = country;
        this.skinType = skinType;
        this.protection = protection;
        this.texture = texture;
        this.fragrance = fragrance;
        this.packType = packType;

        System.out.println("Parameterized Constructor Called");
    }


    void display() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("SPF: " + spf);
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
        System.out.println("Usage: " + usage);
        System.out.println("Country: " + country);
        System.out.println("Skin Type: " + skinType);
        System.out.println("Protection: " + protection);
        System.out.println("Texture: " + texture);
        System.out.println("Fragrance: " + fragrance);
        System.out.println("Pack Type: " + packType);
    }
}