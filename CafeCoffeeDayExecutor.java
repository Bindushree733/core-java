class CafeCoffeeDayExecutor {

    public static void main(String[] args) {

        CafeCoffeeDay c1 = new CafeCoffeeDay(1, "Cafe Coffee Day", "Bangalore",
                "V G Siddhartha", 1996, 1700, "Bangalore", 5,
                new Coffee(101, "Cappuccino", "Hot Coffee", 180,
                        "Medium", "Milk, Coffee", true, "Foam Milk"));

        CafeCoffeeDay c2 = new CafeCoffeeDay(2, "Cafe Coffee Day", "Mysore",
                "V G Siddhartha", 1996, 1700, "Bangalore", 5,
                new Coffee(102, "Latte", "Hot Coffee", 190,
                        "Large", "Espresso, Milk", true, "Creamy Taste"));

        CafeCoffeeDay c3 = new CafeCoffeeDay(3, "Cafe Coffee Day", "Hyderabad",
                "V G Siddhartha", 1996, 1700, "Bangalore", 5,
                new Coffee(103, "Mocha", "Hot Coffee", 200,
                        "Medium", "Coffee, Chocolate", true, "Chocolate Flavor"));

        CafeCoffeeDay c4 = new CafeCoffeeDay(4, "Cafe Coffee Day", "Chennai",
                "V G Siddhartha", 1996, 1700, "Bangalore", 5,
                new Coffee(104, "Cold Coffee", "Cold", 170,
                        "Large", "Milk, Ice", false, "Chilled Coffee"));

        CafeCoffeeDay c5 = new CafeCoffeeDay(5, "Cafe Coffee Day", "Mumbai",
                "V G Siddhartha", 1996, 1700, "Bangalore", 5,
                new Coffee(105, "Espresso", "Hot Coffee", 150,
                        "Small", "Pure Coffee", true, "Strong Taste"));

        c1.getCoffeeDetails();
        c2.getCoffeeDetails();
        c3.getCoffeeDetails();
        c4.getCoffeeDetails();
        c5.getCoffeeDetails();
    }
}