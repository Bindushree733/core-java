class BigDaddy {

    int bigDaddyId;
    String bigDaddyName;
    String location;
    int tables;
    String owner;
    String type;
    double entryFee;
    int rating;

    Casino casino;

    BigDaddy(int bigDaddyId, String bigDaddyName, String location,
             int tables, String owner, String type,
             double entryFee, int rating, Casino casino) {

        this.bigDaddyId = bigDaddyId;
        this.bigDaddyName = bigDaddyName;
        this.location = location;
        this.tables = tables;
        this.owner = owner;
        this.type = type;
        this.entryFee = entryFee;
        this.rating = rating;
        this.casino = casino;
    }

    public void getCasinoDetails() {

        System.out.println("BigDaddy Id: " + bigDaddyId);
        System.out.println("BigDaddy Name: " + bigDaddyName);
        System.out.println("Location: " + location);
        System.out.println("Tables: " + tables);
        System.out.println("Owner: " + owner);
        System.out.println("Type: " + type);
        System.out.println("Entry Fee: " + entryFee);
        System.out.println("Rating: " + rating);

        casino.getCasinoDetails();

        System.out.println("------------------------------------");
    }
}