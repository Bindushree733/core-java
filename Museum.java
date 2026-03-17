class Museum {

    int museumId;
    String museumName;
    String location;
    int establishedYear;
    String founder;
    int totalArtifacts;
    double entryFee;
    int rating;

    Diamond diamond;

    Museum(int museumId, String museumName, String location,
           int establishedYear, String founder,
           int totalArtifacts, double entryFee,
           int rating, Diamond diamond) {

        this.museumId = museumId;
        this.museumName = museumName;
        this.location = location;
        this.establishedYear = establishedYear;
        this.founder = founder;
        this.totalArtifacts = totalArtifacts;
        this.entryFee = entryFee;
        this.rating = rating;
        this.diamond = diamond;
    }

    public void getDiamondDetails() {

        System.out.println("Museum Id: " + museumId);
        System.out.println("Museum Name: " + museumName);
        System.out.println("Location: " + location);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Founder: " + founder);
        System.out.println("Total Artifacts: " + totalArtifacts);
        System.out.println("Entry Fee: " + entryFee);
        System.out.println("Rating: " + rating);

        diamond.getDiamondDetails();

        System.out.println("------------------------------------");
    }
}