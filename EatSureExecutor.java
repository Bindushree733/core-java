class EatSureExecutor {
    public static void main(String[] args) {

        double single = EatSure.search("Classic Veg Thali");
        System.out.println("Single Price: " + single);

        double total = EatSure.search("Classic Veg Thali", 4);
        System.out.println("Total Price for 4 items: " + total);
    }
}