class PlayStoreExecutor {

    public static void main(String[] args) {

        PlayStore s1 = new PlayStore(1, "Google Play", "Google", 3000000, "Alphabet", "Android", 11000000, 5,
                new Application(101, "WhatsApp", "Communication", "Meta", 75, 500000000, 4.3, true));

        PlayStore s2 = new PlayStore(2, "Google Play", "Google", 3000000, "Alphabet", "Android", 11000000, 5,
                new Application(102, "Instagram", "Social Media", "Meta", 90, 400000000, 4.4, true));

        PlayStore s3 = new PlayStore(3, "Google Play", "Google", 3000000, "Alphabet", "Android", 11000000, 5,
                new Application(103, "Facebook", "Social Media", "Meta", 85, 350000000, 4.2, true));

        PlayStore s4 = new PlayStore(4, "Google Play", "Google", 3000000, "Alphabet", "Android", 11000000, 5,
                new Application(104, "YouTube", "Entertainment", "Google", 120, 600000000, 4.6, true));

        PlayStore s5 = new PlayStore(5, "Google Play", "Google", 3000000, "Alphabet", "Android", 11000000, 5,
                new Application(105, "Telegram", "Communication", "Telegram LLC", 60, 200000000, 4.5, true));

        s1.getApplicationDetails();
        s2.getApplicationDetails();
        s3.getApplicationDetails();
        s4.getApplicationDetails();
        s5.getApplicationDetails();
    }
}