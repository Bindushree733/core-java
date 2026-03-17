class Wire {

   
    int id;
    int price;
    int length;
    int thickness;
    int stock;
    int warranty;
    int voltage;
    int capacity;

    double weight;
    double resistance;

    String brand;
    String type;
    String color;
    String material;
    String usage;
    String country;
    String insulation;
    String quality;
    String flexibility;
    String coating;

   
    Wire() {
        System.out.println("Default Constructor Called");
    }

   
    Wire(int id,int price,int length,int thickness,int stock,int warranty,int voltage,int capacity,double weight,double resistance,
        String brand,String type,String color,String material,String usage,String country,String insulation,String quality,String flexibility,
       String coating) {

        this(); 

        this.id = id;
        this.price = price;
        this.length = length;
        this.thickness = thickness;
        this.stock = stock;
        this.warranty = warranty;
        this.voltage = voltage;
        this.capacity = capacity;
        this.weight = weight;
        this.resistance = resistance;
        this.brand = brand;
        this.type = type;
        this.color = color;
        this.material = material;
        this.usage = usage;
        this.country = country;
        this.insulation = insulation;
        this.quality = quality;
        this.flexibility = flexibility;
        this.coating = coating;

        System.out.println("Parameterized Constructor Called");
    }

    
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("Length: " + length);
        System.out.println("Thickness: " + thickness);
        System.out.println("Stock: " + stock);
        System.out.println("Warranty: " + warranty);
        System.out.println("Voltage: " + voltage);
        System.out.println("Capacity: " + capacity);
        System.out.println("Weight: " + weight);
        System.out.println("Resistance: " + resistance);
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Color: " + color);
        System.out.println("Material: " + material);
        System.out.println("Usage: " + usage);
        System.out.println("Country: " + country);
        System.out.println("Insulation: " + insulation);
        System.out.println("Quality: " + quality);
        System.out.println("Flexibility: " + flexibility);
        System.out.println("Coating: " + coating);
    }
}