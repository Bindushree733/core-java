class DominosExecutor {

    public static void main(String[] args) {

        String foodName = "Farmhouse Pizza";

        double price = Dominos.search(foodName);

        System.out.println("The food name is " + foodName + " and price is " + price);
    }
}
