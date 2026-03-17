class LensKart {

    int lensKartId;
    String storeName;
    String location;
    int branches;
    String founder;
    String serviceType;
    double revenue;
    int rating;

    Frame frame;

    LensKart(int lensKartId, String storeName, String location,
             int branches, String founder, String serviceType,
             double revenue, int rating, Frame frame) {

        this.lensKartId = lensKartId;
        this.storeName = storeName;
        this.location = location;
        this.branches = branches;
        this.founder = founder;
        this.serviceType = serviceType;
        this.revenue = revenue;
        this.rating = rating;
        this.frame = frame;
    }

    public void getFrameDetails() {

        System.out.println("LensKart Id: " + lensKartId);
        System.out.println("Store Name: " + storeName);
        System.out.println("Location: " + location);
        System.out.println("Branches: " + branches);
        System.out.println("Founder: " + founder);
        System.out.println("Service Type: " + serviceType);
        System.out.println("Revenue: " + revenue);
        System.out.println("Rating: " + rating);

        frame.getFrameDetails();

        System.out.println("------------------------------------");
    }
}