class ComedyShow {

    
    int id;
    int ticketPrice;
    int duration;
    int rating;
    int seats;
    int shows;
    int audience;
    int discount;

    double revenue;
    double cost;

    String name;
    String comedian;
    String venue;
    String city;
    String country;
    String language;
    String type;
    String platform;
    String timing;
    String category;

   
    ComedyShow() {
        this(1, 500, 120, 5, 200, 3, 150, 10, 10000.0, 5000.0, "Laugh Riot", "Kapil Sharma", "Hall A", "Bangalore", "India", "Hindi", "Stand-up", "Live", "Evening", "Entertainment");
        System.out.println("Default Constructor Called");
    }

    
    ComedyShow(int id, int ticketPrice, int duration, int rating, int seats, int shows, int audience, int discount, double revenue, double cost, String name, String comedian, String venue, String city, String country, String language, String type, String platform, String timing, String category) {

        this.id = id;
        this.ticketPrice = ticketPrice;
        this.duration = duration;
        this.rating = rating;
        this.seats = seats;
        this.shows = shows;
        this.audience = audience;
        this.discount = discount;
        this.revenue = revenue;
        this.cost = cost;
        this.name = name;
        this.comedian = comedian;
        this.venue = venue;
        this.city = city;
        this.country = country;
        this.language = language;
        this.type = type;
        this.platform = platform;
        this.timing = timing;
        this.category = category;

        System.out.println("Parameterized Constructor Called");
    }

   
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Duration: " + duration);
        System.out.println("Rating: " + rating);
        System.out.println("Seats: " + seats);
        System.out.println("Shows: " + shows);
        System.out.println("Audience: " + audience);
        System.out.println("Discount: " + discount);
        System.out.println("Revenue: " + revenue);
        System.out.println("Cost: " + cost);
        System.out.println("Name: " + name);
        System.out.println("Comedian: " + comedian);
        System.out.println("Venue: " + venue);
        System.out.println("City: " + city);
        System.out.println("Country: " + country);
        System.out.println("Language: " + language);
        System.out.println("Type: " + type);
        System.out.println("Platform: " + platform);
        System.out.println("Timing: " + timing);
        System.out.println("Category: " + category);
    }
}