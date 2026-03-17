class Shop {

    int shopId;
    String shopName;
    String category;
    String brand;
    int employees;
    double profit;

    Shop(int shopId, String shopName, String category,
         String brand, int employees, double profit) {

        this.shopId = shopId;
        this.shopName = shopName;
        this.category = category;
        this.brand = brand;
        this.employees = employees;
        this.profit = profit;
    }

    public void getShopDetails() {

        System.out.println("The shop id is " + shopId);
        System.out.println("The shop name is " + shopName);
        System.out.println("The shop category is " + category);
        System.out.println("The shop brand is " + brand);
        System.out.println("The shop employees are " + employees);
        System.out.println("The shop profit is " + profit);
    }
}