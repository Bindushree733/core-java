class SalonExecutor {

    public static void main(String[] args) {

        Salon s1 = new Salon(1, "Style Studio", "Bangalore", "Ramesh",
                2010, 8, "9 AM", 5,
                new Service(101, "Hair Cut", "Hair", 300,
                        30, "Arjun", false, "Basic Hair Cutting"));

        Salon s2 = new Salon(2, "Glow Salon", "Mysore", "Mahesh",
                2012, 6, "10 AM", 4,
                new Service(102, "Facial", "Skin", 800,
                        60, "Priya", true, "Skin Glow Facial"));

        Salon s3 = new Salon(3, "Urban Style", "Hyderabad", "Karthik",
                2015, 10, "9 AM", 5,
                new Service(103, "Hair Coloring", "Hair", 1200,
                        90, "Sanjay", true, "Premium Hair Coloring"));

        Salon s4 = new Salon(4, "Beauty Hub", "Chennai", "Anita",
                2013, 7, "10 AM", 4,
                new Service(104, "Manicure", "Nails", 500,
                        40, "Divya", false, "Hand Nail Care"));

        Salon s5 = new Salon(5, "Luxury Salon", "Mumbai", "Amit",
                2018, 12, "9 AM", 5,
                new Service(105, "Pedicure", "Nails", 600,
                        45, "Riya", false, "Foot Nail Care"));

        s1.getServiceDetails();
        s2.getServiceDetails();
        s3.getServiceDetails();
        s4.getServiceDetails();
        s5.getServiceDetails();
    }
}