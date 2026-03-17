class Salon {

    int salonId;
    String salonName;
    String location;
    String ownerName;
    int establishedYear;
    int totalStaff;
    String openingTime;
    int rating;

    Service service;

    Salon(int salonId, String salonName, String location,
          String ownerName, int establishedYear, int totalStaff,
          String openingTime, int rating, Service service) {

        this.salonId = salonId;
        this.salonName = salonName;
        this.location = location;
        this.ownerName = ownerName;
        this.establishedYear = establishedYear;
        this.totalStaff = totalStaff;
        this.openingTime = openingTime;
        this.rating = rating;
        this.service = service;
    }

    public void getServiceDetails() {

        System.out.println("Salon Id: " + salonId);
        System.out.println("Salon Name: " + salonName);
        System.out.println("Location: " + location);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Total Staff: " + totalStaff);
        System.out.println("Opening Time: " + openingTime);
        System.out.println("Rating: " + rating);

        service.getServiceDetails();

        System.out.println("------------------------------------");
    }
}