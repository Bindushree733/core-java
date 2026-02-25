class ZeptoExecutor {

    public static void main(String[] args) {

        String foodName = "Ready To Eat Poha";

        double price = Zepto.search(foodName);

        System.out.println("The product name is " + foodName + " and price is " + price);
		
		double total=Zepto.search("Ready To Eat Poha",2);
		System.out.println("total price"+total);
    }
}
