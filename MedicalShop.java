class MedicalShop {

   
    int id;
    int licenseNo;
    int stock;
    int rating;
    int medicines;
    int staff;
    int discount;
    int customers;

    double revenue;
    double cost;

    String name;
    String owner;
    String location;
    String city;
    String country;
    String type;
    String service;
    String availability;
    String contact;
    String timing;

    
    MedicalShop() {
        this(1, 12345, 500, 5, 200, 10, 15, 300, 50000.0, 30000.0, "Apollo Pharmacy", "Ramesh", "Main Road", "Bangalore", "India", "Retail", "24x7", "Available", "9876543210", "Day & Night");
        System.out.println("Default Constructor Called");
    }

    
    MedicalShop(int id, int licenseNo, int stock, int rating, int medicines, int staff, int discount, int customers, double revenue, double cost, String name, String owner, String location, String city, String country, String type, String service, String availability, String contact, String timing) {

        this.id = id;
        this.licenseNo = licenseNo;
        this.stock = stock;
        this.rating = rating;
        this.medicines = medicines;
        this.staff = staff;
        this.discount = discount;
        this.customers = customers;
        this.revenue = revenue;
        this.cost = cost;
        this.name = name;
        this.owner = owner;
        this.location = location;
        this.city = city;
        this.country = country;
        this.type = type;
        this.service = service;
        this.availability = availability;
        this.contact = contact;
        this.timing = timing;

        System.out.println("Parameterized Constructor Called");
    }

    
    void display() {
        System.out.println("ID: " + id);
        System.out.println("License No: " + licenseNo);
        System.out.println("Stock: " + stock);
        System.out.println("Rating: " + rating);
        System.out.println("Medicines: " + medicines);
        System.out.println("Staff: " + staff);
        System.out.println("Discount: " + discount);
        System.out.println("Customers: " + customers);
        System.out.println("Revenue: " + revenue);
        System.out.println("Cost: " + cost);
        System.out.println("Name: " + name);
        System.out.println("Owner: " + owner);
        System.out.println("Location: " + location);
        System.out.println("City: " + city);
        System.out.println("Country: " + country);
        System.out.println("Type: " + type);
        System.out.println("Service: " + service);
        System.out.println("Availability: " + availability);
        System.out.println("Contact: " + contact);
        System.out.println("Timing: " + timing);
    }
}