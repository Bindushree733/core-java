class Zepto {

    
    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "Ready To Eat Poha") {
            price = 48.00;
        }
        else if (foodName == "Instant Upma Cup") {
            price = 52.00;
        }
        else if (foodName == "Cup Noodles Masala") {
            price = 45.00;
        }
        else if (foodName == "Cheese Maggi Pack") {
            price = 38.00;
        }
        else if (foodName == "Veg Mayo Sandwich Pack") {
            price = 72.00;
        }
        else if (foodName == "Chicken Mayo Sandwich Pack") {
            price = 95.00;
        }
        else if (foodName == "Frozen Veg Nuggets") {
            price = 120.00;
        }
        else if (foodName == "Frozen Chicken Nuggets") {
            price = 165.00;
        }
        else if (foodName == "Frozen French Fries") {
            price = 110.00;
        }
        else if (foodName == "Paneer Cubes 200g") {
            price = 85.00;
        }
        else if (foodName == "Fresh Bread Loaf") {
            price = 35.00;
        }
        else if (foodName == "Brown Bread Loaf") {
            price = 42.00;
        }
        else if (foodName == "Butter 100g Pack") {
            price = 58.00;
        }
        else if (foodName == "Cheese Slices Pack") {
            price = 92.00;
        }
        else if (foodName == "Fresh Cream 200ml") {
            price = 60.00;
        }
        else if (foodName == "Greek Yogurt Cup") {
            price = 75.00;
        }
        else if (foodName == "Chocolate Ice Cream Tub") {
            price = 140.00;
        }
        else if (foodName == "Vanilla Ice Cream Tub") {
            price = 130.00;
        }
        else if (foodName == "Strawberry Yogurt Drink") {
            price = 55.00;
        }
        else if (foodName == "Cold Coffee Bottle") {
            price = 68.00;
        }
        else if (foodName == "Energy Drink Can") {
            price = 110.00;
        }
        else if (foodName == "Protein Bar Chocolate") {
            price = 95.00;
        }
        else if (foodName == "Oats Breakfast Pack") {
            price = 78.00;
        }
        else if (foodName == "Cornflakes 250g Pack") {
            price = 88.00;
        }
        else if (foodName == "Peanut Butter Jar") {
            price = 150.00;
        }
        else if (foodName == "Almonds 100g Pack") {
            price = 160.00;
        }
        else if (foodName == "Cashews 100g Pack") {
            price = 170.00;
        }
        else if (foodName == "Raisins 100g Pack") {
            price = 90.00;
        }
        else if (foodName == "Banana Chips Pack") {
            price = 65.00;
        }
        else if (foodName == "Potato Chips Family Pack") {
            price = 95.00;
        }
        else if (foodName == "Nacho Chips Pack") {
            price = 85.00;
        }
        else if (foodName == "Salsa Dip Jar") {
            price = 75.00;
        }
        else if (foodName == "Tomato Ketchup Bottle") {
            price = 60.00;
        }
        else if (foodName == "Mayonnaise Jar") {
            price = 82.00;
        }
        else if (foodName == "Instant Pasta Pack") {
            price = 48.00;
        }
        else if (foodName == "Ready Dal Makhani Pack") {
            price = 110.00;
        }
        else if (foodName == "Ready Rajma Chawal Pack") {
            price = 115.00;
        }
        else if (foodName == "Frozen Paratha Pack") {
            price = 98.00;
        }
        else if (foodName == "Frozen Chapati Pack") {
            price = 88.00;
        }
        else if (foodName == "Chocolate Cookies Pack") {
            price = 55.00;
        }
        else if (foodName == "Cream Biscuits Pack") {
            price = 45.00;
        }
        else if (foodName == "Salted Peanuts Pack") {
            price = 50.00;
        }
        else if (foodName == "Trail Mix Pack") {
            price = 120.00;
        }
        else if (foodName == "Fresh Apple Pack") {
            price = 140.00;
        }
        else if (foodName == "Fresh Banana Pack") {
            price = 60.00;
        }
        else if (foodName == "Fresh Orange Pack") {
            price = 130.00;
        }
        else if (foodName == "Milk 1L Pack") {
            price = 58.00;
        }
        else if (foodName == "Curd 500g Pack") {
            price = 42.00;
        }
        else if (foodName == "Paneer Stuffed Kulcha Pack") {
            price = 125.00;
        }
        else {
            System.out.println("Product not available in Zepto");
        }

        return price;
    }

    
    public static double search(String foodName, int quantity) {
        double singlePrice = search(foodName);
        return singlePrice * quantity;
    }
}