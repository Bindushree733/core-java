class TrainExecutor {

    public static void main(String[] args) {

        Train t1 = new Train(101, "Shatabdi", "Bangalore", "Chennai", 12, 850,
                new Boggy(1, "AC", 72, "Blue", "ICF", 40.5));

        Train t2 = new Train(102, "Rajdhani", "Delhi", "Mumbai", 15, 1200,
                new Boggy(2, "Sleeper", 64, "Red", "BEML", 42.0));

        Train t3 = new Train(103, "Duronto", "Kolkata", "Delhi", 10, 1000,
                new Boggy(3, "AC", 70, "Green", "ICF", 39.5));

        Train t4 = new Train(104, "GaribRath", "Patna", "Delhi", 14, 700,
                new Boggy(4, "3AC", 72, "Blue", "RWF", 41.2));

        Train t5 = new Train(105, "VandeBharat", "Chennai", "Mysore", 8, 900,
                new Boggy(5, "Executive", 52, "White", "ICF", 38.5));

        t1.getBoggyDetails();
        t2.getBoggyDetails();
        t3.getBoggyDetails();
        t4.getBoggyDetails();
        t5.getBoggyDetails();
    }
}