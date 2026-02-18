class EatSureExecutor {

    public static void main(String[] args) {

        String foodName = "Classic Veg Thali";

        double price = EatSure.search(foodName);

        System.out.println("The food name is " + foodName + " and price is " + price);
    }
}
