class FoodPandaExecutor {
    public static void main(String[] args) {

        double single = FoodPanda.search("Veg Dum Biryani");
        System.out.println("Single Price: " + single);

        double total = FoodPanda.search("Veg Dum Biryani", 3);
        System.out.println("Total Price for 3 items: " + total);
    }
}