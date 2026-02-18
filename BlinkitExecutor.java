class BlinkitExecutor {

    public static void main(String[] args) {

        String foodName = "Organic Brown Rice 1kg";

        double price = Blinkit.search(foodName);

        System.out.println("The product name is " + foodName + " and price is " + price);
    }
}
