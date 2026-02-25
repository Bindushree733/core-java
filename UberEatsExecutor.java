class UberEatsExecutor {
    public static void main(String[] args) {

        double single = UberEats.search("Butter Chicken");
        System.out.println("Single Price: " + single);

        double total = UberEats.search("Butter Chicken", 3);
        System.out.println("Total Price for 3 items: " + total);
    }
}