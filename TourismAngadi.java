class TourismAngadi {

    int tourismId;
    String agencyName;
    String location;
    String owner;
    int establishedYear;
    int totalPackages;
    String contactNumber;
    int rating;

    Package pack;

    TourismAngadi(int tourismId, String agencyName, String location,
                  String owner, int establishedYear, int totalPackages,
                  String contactNumber, int rating, Package pack) {

        this.tourismId = tourismId;
        this.agencyName = agencyName;
        this.location = location;
        this.owner = owner;
        this.establishedYear = establishedYear;
        this.totalPackages = totalPackages;
        this.contactNumber = contactNumber;
        this.rating = rating;
        this.pack = pack;
    }

    public void getPackageDetails() {

        System.out.println("Tourism Id: " + tourismId);
        System.out.println("Agency Name: " + agencyName);
        System.out.println("Location: " + location);
        System.out.println("Owner: " + owner);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Total Packages: " + totalPackages);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Rating: " + rating);

        pack.getPackageDetails();

        System.out.println("------------------------------------");
    }
}