class FoodPandaExecutor {

    public static void main(String[] args) {

        String foodName = "Veg Dum Biryani";

        double price = FoodPanda.search(foodName);

        System.out.println("The food name is " + foodName + " and price is " + price);
    }
}
