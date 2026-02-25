class BlinkitExecutor {
    public static void main(String[] args) {

        double single = Blinkit.search("Organic Brown Rice 1kg");
        System.out.println("Single Price: " + single);

        double total = Blinkit.search("Organic Brown Rice 1kg", 4);
        System.out.println("Total Price for 4 items: " + total);
    }
}