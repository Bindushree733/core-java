class Application {

    int appId;
    String appName;
    String category;
    String developer;
    double size;
    int downloads;
    double rating;
    boolean free;

    Application(int appId, String appName, String category,
                String developer, double size, int downloads,
                double rating, boolean free) {

        this.appId = appId;
        this.appName = appName;
        this.category = category;
        this.developer = developer;
        this.size = size;
        this.downloads = downloads;
        this.rating = rating;
        this.free = free;
    }

    public void getApplicationDetails() {

        System.out.println("App Id: " + appId);
        System.out.println("App Name: " + appName);
        System.out.println("Category: " + category);
        System.out.println("Developer: " + developer);
        System.out.println("Size: " + size + " MB");
        System.out.println("Downloads: " + downloads);
        System.out.println("Rating: " + rating);
        System.out.println("Free: " + free);
    }
}