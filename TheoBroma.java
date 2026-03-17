class TheoBroma {

    
    int id;
    int price;
    int quantity;
    int rating;
    int stock;
    int deliveryTime;
    int discount;
    int orders;

    double weight;
    double cost;

    String name;
    String type;
    String flavor;
    String bakery;
    String city;
    String country;
    String packaging;
    String quality;
    String category;
    String service;

    
    TheoBroma() {
        System.out.println("Default Constructor Called");
    }

   
    TheoBroma(int id, int price, int quantity, int rating, int stock, int deliveryTime, int discount, int orders, double weight, double cost, String name, String type, String flavor, String bakery, String city, String country, String packaging, String quality, String category, String service) {

        this(); 

        this.id = id;
        this.price = price;
        this.quantity = quantity;
        this.rating = rating;
        this.stock = stock;
        this.deliveryTime = deliveryTime;
        this.discount = discount;
        this.orders = orders;
        this.weight = weight;
        this.cost = cost;
        this.name = name;
        this.type = type;
        this.flavor = flavor;
        this.bakery = bakery;
        this.city = city;
        this.country = country;
        this.packaging = packaging;
        this.quality = quality;
        this.category = category;
        this.service = service;

        System.out.println("Parameterized Constructor Called");
    }

   
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Rating: " + rating);
        System.out.println("Stock: " + stock);
        System.out.println("Delivery Time: " + deliveryTime);
        System.out.println("Discount: " + discount);
        System.out.println("Orders: " + orders);
        System.out.println("Weight: " + weight);
        System.out.println("Cost: " + cost);
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Flavor: " + flavor);
        System.out.println("Bakery: " + bakery);
        System.out.println("City: " + city);
        System.out.println("Country: " + country);
        System.out.println("Packaging: " + packaging);
        System.out.println("Quality: " + quality);
        System.out.println("Category: " + category);
        System.out.println("Service: " + service);
    }
}