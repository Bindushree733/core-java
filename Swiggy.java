class Swiggy {

    
    public static double search(String foodName) {

        double price = 0.0;

        if (foodName == "Rasmalai") {
            price = 55.00;
        } else if (foodName == "Veg Wrap") {
            price = 89.00;
        } else if (foodName == "Paneer Tikka Roll") {
            price = 129.00;
        } else if (foodName == "Cheese Burst Pizza") {
            price = 279.00;
        } else if (foodName == "BBQ Chicken Wings") {
            price = 199.00;
        } else if (foodName == "Veg Manchow Soup") {
            price = 69.00;
        } else if (foodName == "Chicken Manchurian") {
            price = 189.00;
        } else if (foodName == "Hakka Noodles") {
            price = 138.00;
        } else if (foodName == "Schezwan Fried Rice") {
            price = 182.00;
        } else if (foodName == "Veg Clear Soup") {
            price = 79.00;
        } else if (foodName == "Chicken Keema") {
            price = 56.00;
        } else if (foodName == "Mutton Biryani") {
            price = 299.00;
        } else if (foodName == "Egg Curry") {
            price = 119.00;
        } else if (foodName == "Prawn Fry") {
            price = 249.00;
        } else if (foodName == "Chow Chow Bath") {
            price = 65.00;
        } else if (foodName == "Fish Biryani") {
            price = 269.00;
        } else if (foodName == "Veg Kofta") {
            price = 190.00;
        } else if (foodName == "Malai Kofta") {
            price = 150.00;
        } else if (foodName == "Tandoori Chicken") {
            price = 260.00;
        } else if (foodName == "Chicken 65") {
            price = 170.00;
        } else if (foodName == "Andhra Meals") {
            price = 180.00;
        } else if (foodName == "North Indian Thali") {
            price = 199.00;
        } else if (foodName == "South Indian Meals") {
            price = 149.00;
        } else if (foodName == "Veg Deluxe Thali") {
            price = 170.00;
        } else if (foodName == "Paneer Lababdar") {
            price = 180.00;
        } else if (foodName == "Stuffed Kulcha") {
            price = 59.00;
        } else if (foodName == "Veg Puffs") {
            price = 35.00;
        } else if (foodName == "Chicken Puffs") {
            price = 45.00;
        } else if (foodName == "Sabudana Khichdi") {
            price = 65.00;
        } else if (foodName == "Cheese Sandwich") {
            price = 109.00;
        } else if (foodName == "Corn Cheese Balls") {
            price = 119.00;
        } else if (foodName == "Veg Cutlet") {
            price = 59.00;
        } else if (foodName == "Chicken Lollipop") {
            price = 95.00;
        } else if (foodName == "Veg Sheekh Kebab") {
            price = 130.00;
        } else if (foodName == "Chicken Sheekh Kebab") {
            price = 189.00;
        } else if (foodName == "Peri Peri Fries") {
            price = 99.00;
        } else if (foodName == "Crispy Corn") {
            price = 129.00;
        } else if (foodName == "Veg Spring Dosa") {
            price = 89.00;
        } else if (foodName == "Paneer Dosa") {
            price = 160.00;
        } else if (foodName == "Mysore Pak") {
            price = 109.00;
        } else if (foodName == "Jalebi") {
            price = 40.00;
        } else if (foodName == "Kaju Katli") {
            price = 199.00;
        } else if (foodName == "Chocolate Pastry") {
            price = 89.00;
        } else if (foodName == "Black Forest Cake") {
            price = 145.00;
        } else if (foodName == "Red Velvet Cake") {
            price = 125.00;
        } else if (foodName == "Mango Milkshake") {
            price = 99.00;
        } else if (foodName == "Oreo Shake") {
            price = 199.00;
        } else if (foodName == "Strawberry Shake") {
            price = 109.00;
        } else if (foodName == "Tender Coconut Water") {
            price = 60.00;
        } else if (foodName == "Fresh Lime Soda") {
            price = 50.00;
        } else if (foodName == "Buttermilk") {
            price = 29.00;
        } else if (foodName == "Masala Tea") {
            price = 20.00;
        } else if (foodName == "Green Tea") {
            price = 25.00;
        } else if (foodName == "Cappuccino") {
            price = 129.00;
        } else if (foodName == "Espresso") {
            price = 99.00;
        } else {
            System.out.println("food name not found");
        }

        return price;
    }

    
    public static double search(String foodName, int quantity) {
        double singlePrice = search(foodName);
        return singlePrice * quantity;
    }
}