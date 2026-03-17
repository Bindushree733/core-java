class Formula1Executor {

    public static void main(String[] args) {

        Formula1 f1 = new Formula1(1, "Monaco GP", "Monaco", 78, "Rolex", 5000000,
                new Franchise(101, "Red Bull", "Christian Horner", "Austria", 2, 300000000));

        Formula1 f2 = new Formula1(2, "Italian GP", "Italy", 53, "Pirelli", 4000000,
                new Franchise(102, "Ferrari", "John Elkann", "Italy", 2, 350000000));

        Formula1 f3 = new Formula1(3, "British GP", "UK", 52, "Aramco", 4500000,
                new Franchise(103, "Mercedes", "Toto Wolff", "Germany", 2, 320000000));

        Formula1 f4 = new Formula1(4, "Singapore GP", "Singapore", 61, "Singapore Airlines", 4200000,
                new Franchise(104, "McLaren", "Zak Brown", "UK", 2, 280000000));

        Formula1 f5 = new Formula1(5, "Australian GP", "Australia", 58, "Heineken", 3800000,
                new Franchise(105, "Alpine", "Laurent Rossi", "France", 2, 250000000));

        f1.getFranchiseDetails();
        f2.getFranchiseDetails();
        f3.getFranchiseDetails();
        f4.getFranchiseDetails();
        f5.getFranchiseDetails();
    }
}