class DominosExecutor {
    public static void main(String[] args) {

        double single = Dominos.search("Farmhouse Pizza");
        System.out.println("Single Price: " + single);

        double total = Dominos.search("Farmhouse Pizza", 3);
        System.out.println("Total Price for 3 items: " + total);
    }
}