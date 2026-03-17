class Coffee {

    int coffeeId;
    String coffeeName;
    String type;
    double price;
    String size;
    String ingredients;
    boolean hot;
    String speciality;

    Coffee(int coffeeId, String coffeeName, String type, double price,
           String size, String ingredients, boolean hot, String speciality) {

        this.coffeeId = coffeeId;
        this.coffeeName = coffeeName;
        this.type = type;
        this.price = price;
        this.size = size;
        this.ingredients = ingredients;
        this.hot = hot;
        this.speciality = speciality;
    }

    public void getCoffeeDetails() {

        System.out.println("Coffee Id: " + coffeeId);
        System.out.println("Coffee Name: " + coffeeName);
        System.out.println("Type: " + type);
        System.out.println("Price: " + price);
        System.out.println("Size: " + size);
        System.out.println("Ingredients: " + ingredients);
        System.out.println("Hot: " + hot);
        System.out.println("Speciality: " + speciality);
    }
}