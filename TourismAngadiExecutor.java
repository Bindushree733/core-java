class TourismAngadiExecutor {

    public static void main(String[] args) {

        TourismAngadi t1 = new TourismAngadi(1, "Tourism Angadi", "Bangalore", "Ramesh",
                2015, 25, "9876543210", 5,
                new Package(101, "Goa Beach Trip", "Goa", 4, 15000,
                        "Bus", "3 Star", true));

        TourismAngadi t2 = new TourismAngadi(2, "Tourism Angadi", "Mysore", "Mahesh",
                2016, 20, "9123456780", 4,
                new Package(102, "Kerala Backwaters", "Kerala", 5, 20000,
                        "Train", "4 Star", true));

        TourismAngadi t3 = new TourismAngadi(3, "Tourism Angadi", "Hyderabad", "Suresh",
                2014, 30, "9988776655", 5,
                new Package(103, "Manali Snow Tour", "Manali", 6, 25000,
                        "Flight", "4 Star", true));

        TourismAngadi t4 = new TourismAngadi(4, "Tourism Angadi", "Chennai", "Karthik",
                2017, 18, "9012345678", 4,
                new Package(104, "Ooty Hill Station", "Ooty", 3, 12000,
                        "Bus", "3 Star", false));

        TourismAngadi t5 = new TourismAngadi(5, "Tourism Angadi", "Delhi", "Amit",
                2013, 35, "9090909090", 5,
                new Package(105, "Golden Triangle", "Delhi-Agra-Jaipur", 5, 22000,
                        "Bus", "4 Star", true));

        t1.getPackageDetails();
        t2.getPackageDetails();
        t3.getPackageDetails();
        t4.getPackageDetails();
        t5.getPackageDetails();
    }
}