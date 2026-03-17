class Wonderla {

    int wonderlaId;
    String parkName;
    String location;
    int totalRides;
    String owner;
    String openingYear;
    double ticketPrice;
    int rating;

    LazyPool lazyPool;

    Wonderla(int wonderlaId, String parkName, String location,
             int totalRides, String owner, String openingYear,
             double ticketPrice, int rating, LazyPool lazyPool) {

        this.wonderlaId = wonderlaId;
        this.parkName = parkName;
        this.location = location;
        this.totalRides = totalRides;
        this.owner = owner;
        this.openingYear = openingYear;
        this.ticketPrice = ticketPrice;
        this.rating = rating;
        this.lazyPool = lazyPool;
    }

    public void getLazyPoolDetails() {

        System.out.println("Wonderla Id: " + wonderlaId);
        System.out.println("Park Name: " + parkName);
        System.out.println("Location: " + location);
        System.out.println("Total Rides: " + totalRides);
        System.out.println("Owner: " + owner);
        System.out.println("Opening Year: " + openingYear);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Rating: " + rating);

        lazyPool.getLazyPoolDetails();

        System.out.println("--------------------------------------");
    }
}