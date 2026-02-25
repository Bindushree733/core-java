class SwiggyExecutor {
    public static void main(String[] args) {

        double single = Swiggy.search("Rasmalai");
        System.out.println("Single Price: " + single);

        double total = Swiggy.search("Rasmalai", 4);
        System.out.println("Total Price for 4 items: " + total);
    }
}
