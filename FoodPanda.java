class FoodPanda {

    
    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "Veg Dum Biryani") {
            price = 175.00;
        }
        else if (foodName == "Chicken Dum Biryani") {
            price = 245.00;
        }
        else if (foodName == "Paneer Fried Rice") {
            price = 165.00;
        }
        else if (foodName == "Chicken Fried Rice Special") {
            price = 210.00;
        }
        else if (foodName == "Veg Triple Schezwan Rice") {
            price = 190.00;
        }
        else if (foodName == "Chicken Triple Schezwan Rice") {
            price = 240.00;
        }
        else if (foodName == "Veg American Chopsuey") {
            price = 180.00;
        }
        else if (foodName == "Chicken American Chopsuey") {
            price = 225.00;
        }
        else if (foodName == "Paneer Tandoori Pizza") {
            price = 275.00;
        }
        else if (foodName == "Chicken Tandoori Pizza") {
            price = 320.00;
        }
        else if (foodName == "Veg Cheese Burger") {
            price = 145.00;
        }
        else if (foodName == "Chicken Cheese Burger") {
            price = 185.00;
        }
        else if (foodName == "Veg Shawarma Plate") {
            price = 155.00;
        }
        else if (foodName == "Chicken Shawarma Plate") {
            price = 205.00;
        }
        else if (foodName == "Paneer Kathi Roll") {
            price = 135.00;
        }
        else if (foodName == "Chicken Kathi Roll") {
            price = 175.00;
        }
        else if (foodName == "Veg Cheese Momos Steamed") {
            price = 150.00;
        }
        else if (foodName == "Chicken Cheese Momos Steamed") {
            price = 195.00;
        }
        else if (foodName == "Veg Cheese Garlic Naan") {
            price = 75.00;
        }
        else if (foodName == "Chicken Keema Naan") {
            price = 110.00;
        }
        else if (foodName == "Veg Manchurian Dry") {
            price = 165.00;
        }
        else if (foodName == "Chicken Manchurian Dry") {
            price = 210.00;
        }
        else if (foodName == "Veg Crispy Corn Bowl") {
            price = 145.00;
        }
        else if (foodName == "Chicken Crispy Corn Bowl") {
            price = 190.00;
        }
        else if (foodName == "Paneer Butter Kulcha") {
            price = 125.00;
        }
        else if (foodName == "Chicken Butter Kulcha") {
            price = 165.00;
        }
        else if (foodName == "Veg Cheese Loaded Fries") {
            price = 155.00;
        }
        else if (foodName == "Chicken Cheese Loaded Fries") {
            price = 195.00;
        }
        else if (foodName == "Chocolate Donut") {
            price = 65.00;
        }
        else if (foodName == "Glazed Donut") {
            price = 55.00;
        }
        else if (foodName == "Choco Chip Muffin") {
            price = 85.00;
        }
        else if (foodName == "Blueberry Muffin") {
            price = 95.00;
        }
        else if (foodName == "Chocolate Sundae Cup") {
            price = 110.00;
        }
        else if (foodName == "Strawberry Sundae Cup") {
            price = 105.00;
        }
        else if (foodName == "Vanilla Shake Regular") {
            price = 90.00;
        }
        else if (foodName == "Chocolate Shake Regular") {
            price = 110.00;
        }
        else if (foodName == "Mango Smoothie") {
            price = 120.00;
        }
        else if (foodName == "Oreo Smoothie") {
            price = 135.00;
        }
        else if (foodName == "Fresh Lime Mint Cooler") {
            price = 70.00;
        }
        else if (foodName == "Classic Veg Combo Meal") {
            price = 320.00;
        }
        else if (foodName == "Classic Chicken Combo Meal") {
            price = 420.00;
        }
        else if (foodName == "Premium Veg Party Pack") {
            price = 650.00;
        }
        else if (foodName == "Premium Chicken Party Pack") {
            price = 820.00;
        }
        else if (foodName == "Family Veg Feast") {
            price = 900.00;
        }
        else if (foodName == "Family Chicken Feast") {
            price = 1100.00;
        }
        else if (foodName == "Veg Deluxe Platter") {
            price = 480.00;
        }
        else if (foodName == "Chicken Deluxe Platter") {
            price = 650.00;
        }
        else if (foodName == "Ultimate Veg Box") {
            price = 750.00;
        }
        else if (foodName == "Ultimate Chicken Box") {
            price = 950.00;
        }
        else {
            System.out.println("Food not available in FoodPanda");
        }

        return price;
    }

   
    public static double search(String foodName, int quantity) {
        double singlePrice = search(foodName);
        return singlePrice * quantity;
    }
}