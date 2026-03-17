class ZanduBalm {

    int id;
	int price; 
	int quantity; 
	int rating; 
	int stock;
	int expiryYear; 
	int batchNo; 
	int discount;
    double weight; 
	double mrp;
    String name; 
	String type; 
	String brand; 
	String color;
	String manufactureDate; 
	String expiryDate; 
	String usage; 
	String country; 
	String packType; 
	String smell;

    
    ZanduBalm() {
        this(1, 100, 2, 5, 50, 2026, 101, 10,50.5, 120.0,
             "Zandu", "Pain Relief", "Emami", "Green", "01-01-2024", "01-01-2026",
             "Headache", "India", "Bottle", "Herbal");
        System.out.println("Default Constructor Called");
    }

  
    ZanduBalm(int id, int price, int quantity, int rating, int stock, int expiryYear, int batchNo, int discount,
              double weight, double mrp,String name, String type, String brand, String color, String manufactureDate,
			  String expiryDate,String usage, String country, String packType, String smell) {

        this.id = id;
        this.price = price;
        this.quantity = quantity;
        this.rating = rating;
        this.stock = stock;
        this.expiryYear = expiryYear;
        this.batchNo = batchNo;
        this.discount = discount;
        this.weight = weight;
        this.mrp = mrp;
        this.name = name;
        this.type = type;
        this.brand = brand;
        this.color = color;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;
        this.usage = usage;
        this.country = country;
        this.packType = packType;
        this.smell = smell;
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
        System.out.println("MRP: " + mrp);
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Manufacture Date: " + manufactureDate);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Usage: " + usage);
        System.out.println("Country: " + country);
        System.out.println("Pack Type: " + packType);
        System.out.println("Smell: " + smell);
    }
}