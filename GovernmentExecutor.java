class GovernmentExecutor {

    public static void main(String[] args) {

        Government g1 = new Government(1, "India", "Narendra Modi", "BJP",
                1947, "New Delhi", 28, 5,
                new Policy(101, "Digital India", "IT", "2015",
                        100000000, "Citizens", true, "Digital Infrastructure"));

        Government g2 = new Government(2, "India", "Narendra Modi", "BJP",
                1947, "New Delhi", 28, 5,
                new Policy(102, "Make in India", "Industry", "2014",
                        120000000, "Manufacturers", true, "Boost Manufacturing"));

        Government g3 = new Government(3, "India", "Narendra Modi", "BJP",
                1947, "New Delhi", 28, 5,
                new Policy(103, "Skill India", "Skill Development", "2015",
                        80000000, "Youth", true, "Skill Training"));

        Government g4 = new Government(4, "India", "Narendra Modi", "BJP",
                1947, "New Delhi", 28, 5,
                new Policy(104, "Startup India", "Commerce", "2016",
                        70000000, "Entrepreneurs", true, "Startup Support"));

        Government g5 = new Government(5, "India", "Narendra Modi", "BJP",
                1947, "New Delhi", 28, 5,
                new Policy(105, "Swachh Bharat", "Sanitation", "2014",
                        90000000, "Citizens", true, "Clean India"));

        g1.getPolicyDetails();
        g2.getPolicyDetails();
        g3.getPolicyDetails();
        g4.getPolicyDetails();
        g5.getPolicyDetails();
    }
}