class ZomatoExecutor {
    public static void main(String[] args) {

        double single = Zomato.search("burger");
        System.out.println("Single Price: " + single);

        double total = Zomato.search("burger", 4);
        System.out.println("Total Price for 4 burgers: " + total);
    }
}