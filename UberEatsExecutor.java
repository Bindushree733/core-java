class UberEatsExecutor {

    public static void main(String[] args) {

        String foodName = "Butter Chicken";   

        double price = UberEats.search(foodName);

        System.out.println("The food name is " + foodName + " and price is " + price);
    }
}
