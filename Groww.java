class Groww {

    int growwId;
    String platformName;
    String founder;
    String headquarters;
    int establishedYear;
    int totalUsers;
    double revenue;
    int rating;

    Stock stock;

    Groww(int growwId, String platformName, String founder,
          String headquarters, int establishedYear,
          int totalUsers, double revenue,
          int rating, Stock stock) {

        this.growwId = growwId;
        this.platformName = platformName;
        this.founder = founder;
        this.headquarters = headquarters;
        this.establishedYear = establishedYear;
        this.totalUsers = totalUsers;
        this.revenue = revenue;
        this.rating = rating;
        this.stock = stock;
    }

    public void getStockDetails() {

        System.out.println("Groww Id: " + growwId);
        System.out.println("Platform Name: " + platformName);
        System.out.println("Founder: " + founder);
        System.out.println("Headquarters: " + headquarters);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Total Users: " + totalUsers);
        System.out.println("Revenue: " + revenue);
        System.out.println("Rating: " + rating);

        stock.getStockDetails();

        System.out.println("------------------------------------");
    }
}