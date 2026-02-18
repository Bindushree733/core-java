class ZeptoExecutor {

    public static void main(String[] args) {

        String foodName = "Ready To Eat Poha";

        double price = Zepto.search(foodName);

        System.out.println("The product name is " + foodName + " and price is " + price);
    }
}
