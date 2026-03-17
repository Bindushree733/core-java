class ProductionHouseExecutor {

    public static void main(String[] args) {

        ProductionHouse ph1 = new ProductionHouse(1, "Dharma Productions", "Mumbai", 1979,
                "Yash Johar", 50, 500000000, 5,
                new Movie(101, "Kabhi Khushi Kabhi Gham", "Drama", "Karan Johar", 2001, 40000000, "Shah Rukh Khan", true));

        ProductionHouse ph2 = new ProductionHouse(2, "Red Chillies Entertainment", "Mumbai", 2002,
                "Shah Rukh Khan", 30, 300000000, 5,
                new Movie(102, "Chennai Express", "Action Comedy", "Rohit Shetty", 2013, 70000000, "Shah Rukh Khan", true));

        ProductionHouse ph3 = new ProductionHouse(3, "Yash Raj Films", "Mumbai", 1970,
                "Yash Chopra", 80, 800000000, 5,
                new Movie(103, "Pathaan", "Action", "Siddharth Anand", 2023, 250000000, "Shah Rukh Khan", true));

        ProductionHouse ph4 = new ProductionHouse(4, "Hombale Films", "Bangalore", 2012,
                "Vijay Kiragandur", 15, 600000000, 5,
                new Movie(104, "KGF Chapter 2", "Action", "Prashanth Neel", 2022, 100000000, "Yash", true));

        ProductionHouse ph5 = new ProductionHouse(5, "Mythri Movie Makers", "Hyderabad", 2015,
                "Naveen Yerneni", 20, 450000000, 4,
                new Movie(105, "Pushpa", "Action", "Sukumar", 2021, 80000000, "Allu Arjun", true));

        ph1.getMovieDetails();
        ph2.getMovieDetails();
        ph3.getMovieDetails();
        ph4.getMovieDetails();
        ph5.getMovieDetails();
    }
}