class BigDaddyExecutor {

    public static void main(String[] args) {

        BigDaddy b1 = new BigDaddy(1, "BigDaddy Casino Goa", "Goa", 50, "Delta Corp", "Luxury", 2000, 5,
                new Casino(101, "Royal Casino", "Poker", 120, "Arjun", "India", 500000, 200));

        BigDaddy b2 = new BigDaddy(2, "Casino Pride", "Goa", 40, "Pride Group", "Premium", 1500, 4,
                new Casino(102, "Lucky Star", "Roulette", 90, "Ravi", "India", 300000, 150));

        BigDaddy b3 = new BigDaddy(3, "Deltin Royale", "Goa", 70, "Delta Corp", "Luxury", 2500, 5,
                new Casino(103, "Golden Chips", "Blackjack", 140, "Kiran", "India", 700000, 250));

        BigDaddy b4 = new BigDaddy(4, "Deltin Jaqk", "Goa", 45, "Delta Corp", "Premium", 1800, 4,
                new Casino(104, "Silver Wheel", "Slots", 100, "Rahul", "India", 250000, 120));

        BigDaddy b5 = new BigDaddy(5, "Casino Strike", "Goa", 35, "Strike Group", "Standard", 1200, 3,
                new Casino(105, "Lucky Ace", "Poker", 80, "Manoj", "India", 200000, 100));

        b1.getCasinoDetails();
        b2.getCasinoDetails();
        b3.getCasinoDetails();
        b4.getCasinoDetails();
        b5.getCasinoDetails();
    }
}