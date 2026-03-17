class VVPuramExecutor {

    public static void main(String[] args) {

        VVPuram v1 = new VVPuram(1, "VV Puram Food Street", "Bangalore",
                "Street Food", 35, "6 PM", "11 PM", 5,
                new FoodStreet(101, "Dosa Corner", "South Indian",
                        "Butter Dosa", 80, "Ramesh", true, "Masala Dosa"));

        VVPuram v2 = new VVPuram(2, "VV Puram Food Street", "Bangalore",
                "Street Food", 35, "6 PM", "11 PM", 5,
                new FoodStreet(102, "Chaat Point", "North Indian",
                        "Pani Puri", 40, "Suresh", true, "Bhel Puri"));

        VVPuram v3 = new VVPuram(3, "VV Puram Food Street", "Bangalore",
                "Street Food", 35, "6 PM", "11 PM", 5,
                new FoodStreet(103, "Gobi Stall", "Chinese",
                        "Gobi Manchurian", 90, "Mahesh", true, "Chilli Gobi"));

        VVPuram v4 = new VVPuram(4, "VV Puram Food Street", "Bangalore",
                "Street Food", 35, "6 PM", "11 PM", 5,
                new FoodStreet(104, "Ice Cream Stall", "Dessert",
                        "Kulfi", 60, "Kiran", true, "Falooda"));

        VVPuram v5 = new VVPuram(5, "VV Puram Food Street", "Bangalore",
                "Street Food", 35, "6 PM", "11 PM", 5,
                new FoodStreet(105, "Sweet Stall", "Dessert",
                        "Jalebi", 50, "Anil", true, "Rabdi"));

        v1.getFoodStreetDetails();
        v2.getFoodStreetDetails();
        v3.getFoodStreetDetails();
        v4.getFoodStreetDetails();
        v5.getFoodStreetDetails();
    }
}