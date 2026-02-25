class Zomato {

   
    public static double search(String foodName) {
        double price = 0.0;

        if (foodName == "burger") {
            price = 99.00;
        } else if (foodName == "benne dose") {
            price = 80.00;
        } else if (foodName == "pizza") {
            price = 299.00;
        } else if (foodName == "idli") {
            price = 40.00;
        } else if (foodName == "vada pav") {
            price = 45.00;
        } else if (foodName == "pulav") {
            price = 60.00;
        } else if (foodName == "curd rice") {
            price = 45.00;
        } else if (foodName == "tomato bath") {
            price = 38.00;
        } else if (foodName == "pasta") {
            price = 82.00;
        } else if (foodName == "Veg Sandwich") {
            price = 50.00;
        } else if (foodName == "Masala Dosa") {
            price = 55.00;
        } else if (foodName == "Lemon Rice") {
            price = 48.00;
        } else if (foodName == "Upma") {
            price = 65.00;
        } else if (foodName == "Pongal") {
            price = 75.00;
        } else if (foodName == "Chow Chow Bath") {
            price = 65.00;
        } else if (foodName == "Bread Omelette") {
            price = 67.00;
        } else if (foodName == "Veg Noodles") {
            price = 90.00;
        } else if (foodName == "Rava Idli") {
            price = 50.00;
        } else if (foodName == "Kharabath") {
            price = 60.00;
        } else if (foodName == "Vegetable Cutlet") {
            price = 70.00;
        } else if (foodName == "Aloo Paratha") {
            price = 100.00;
        } else if (foodName == "Plain Dosa") {
            price = 30.00;
        } else if (foodName == "Onion Uttapam") {
            price = 87.00;
        } else if (foodName == "Jeera Rice") {
            price = 60.00;
        } else if (foodName == "Gobi Manchurian") {
            price = 60.00;
        } else if (foodName == "Samosa") {
            price = 15.00;
        } else if (foodName == "Poha") {
            price = 30.00;
        } else if (foodName == "Pav Bhaji") {
            price = 65.00;
        } else if (foodName == "Sabudana Khichdi") {
            price = 65.00;
        } else if (foodName == "Curd Sandwich") {
            price = 55.00;
        } else if (foodName == "Veg Roll") {
            price = 40.00;
        } else if (foodName == "Paneer Puff") {
            price = 60.00;
        } else if (foodName == "Egg Bhurji") {
            price = 95.00;
        } else if (foodName == "Mini Thali") {
            price = 150.00;
        } else if (foodName == "Chapati with Curry") {
            price = 100.00;
        } else if (foodName == "Mushroom Fried Rice") {
            price = 125.00;
        } else if (foodName == "Veg Momos") {
            price = 60.00;
        } else if (foodName == "Chicken Biryani") {
            price = 220.00;
        } else if (foodName == "Veg Biryani") {
            price = 160.00;
        } else if (foodName == "Fish Curry") {
            price = 210.00;
        } else if (foodName == "Chicken Tikka") {
            price = 240.00;
        } else if (foodName == "Mutton Curry") {
            price = 280.00;
        } else if (foodName == "Butter Naan") {
            price = 35.00;
        } else if (foodName == "Garlic Naan") {
            price = 45.00;
        } else if (foodName == "Tandoori Roti") {
            price = 25.00;
        } else if (foodName == "Dal Tadka") {
            price = 160.00;
        } else if (foodName == "Rajma Chawal") {
            price = 130.00;
        } else if (foodName == "Chole Bhature") {
            price = 120.00;
        } else if (foodName == "Kadai Paneer") {
            price = 190.00;
        } else if (foodName == "Palak Paneer") {
            price = 170.00;
        } else if (foodName == "Veg Pulao") {
            price = 115.00;
        } else if (foodName == "Hot & Sour Soup") {
            price = 90.00;
        } else if (foodName == "Sweet Corn Soup") {
            price = 85.00;
        } else if (foodName == "Ice Cream Sundae") {
            price = 98.00;
        } else if (foodName == "Gulab Jamun") {
            price = 30.00;
        } else {
            System.out.println("Food not found");
        }

        return price;
    }

    
    public static double search(String foodName, int quantity) {
        double price = search(foodName);
        return price * quantity;
    }
}