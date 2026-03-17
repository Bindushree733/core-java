class MuseumExecutor {

    public static void main(String[] args) {

        Museum m1 = new Museum(1, "National Museum", "Delhi", 1949,
                "Government of India", 200000, 50, 5,
                new Diamond(101, "Kohinoor", 105.6, "Colorless", "Flawless", "India", 100000000, true));

        Museum m2 = new Museum(2, "British Museum", "London", 1753,
                "Sir Hans Sloane", 8000000, 0, 5,
                new Diamond(102, "Cullinan", 3106, "Colorless", "Flawless", "South Africa", 200000000, true));

        Museum m3 = new Museum(3, "Louvre Museum", "Paris", 1793,
                "French Government", 380000, 15, 5,
                new Diamond(103, "Hope Diamond", 45.52, "Blue", "Very Rare", "India", 350000000, true));

        Museum m4 = new Museum(4, "Metropolitan Museum", "New York", 1870,
                "American Society", 2000000, 25, 5,
                new Diamond(104, "Pink Star", 59.6, "Pink", "Flawless", "Africa", 71000000, true));

        Museum m5 = new Museum(5, "Indian Museum", "Kolkata", 1814,
                "Asiatic Society", 100000, 20, 4,
                new Diamond(105, "Regent Diamond", 140.6, "White", "Flawless", "India", 60000000, true));

        m1.getDiamondDetails();
        m2.getDiamondDetails();
        m3.getDiamondDetails();
        m4.getDiamondDetails();
        m5.getDiamondDetails();
    }
}