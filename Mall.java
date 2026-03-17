class Mall {

    int mallId;
    String mallName;
    String mallLocation;
    int floors;
    String ownerName;
    double revenue;

    Shop shop;

    Mall(int mallId, String mallName, String mallLocation,
         int floors, String ownerName, double revenue, Shop shop) {

        this.mallId = mallId;
        this.mallName = mallName;
        this.mallLocation = mallLocation;
        this.floors = floors;
        this.ownerName = ownerName;
        this.revenue = revenue;
        this.shop = shop;
    }

    public void getShopDetails() {

        System.out.println("The mall id is " + mallId);
        System.out.println("The mall name is " + mallName);
        System.out.println("The mall location is " + mallLocation);
        System.out.println("The mall floors are " + floors);
        System.out.println("The mall owner is " + ownerName);
        System.out.println("The mall revenue is " + revenue);

        shop.getShopDetails();

        System.out.println("----------------------------------------");
    }
}