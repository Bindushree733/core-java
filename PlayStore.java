class PlayStore {

    int playStoreId;
    String storeName;
    String developer;
    int totalApps;
    String owner;
    String platform;
    double revenue;
    int rating;

    Application application;

    PlayStore(int playStoreId, String storeName, String developer,
              int totalApps, String owner, String platform,
              double revenue, int rating, Application application) {

        this.playStoreId = playStoreId;
        this.storeName = storeName;
        this.developer = developer;
        this.totalApps = totalApps;
        this.owner = owner;
        this.platform = platform;
        this.revenue = revenue;
        this.rating = rating;
        this.application = application;
    }

    public void getApplicationDetails() {

        System.out.println("PlayStore Id: " + playStoreId);
        System.out.println("Store Name: " + storeName);
        System.out.println("Developer: " + developer);
        System.out.println("Total Apps: " + totalApps);
        System.out.println("Owner: " + owner);
        System.out.println("Platform: " + platform);
        System.out.println("Revenue: " + revenue);
        System.out.println("Rating: " + rating);

        application.getApplicationDetails();

        System.out.println("------------------------------------");
    }
}