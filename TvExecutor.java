class TvExecutor {

    public static void main(String[] args) {

        Tv tv1 = new Tv(1, "Samsung", "Neo QLED", 55, "LED", "4K", 80000, 5,
                new Channel(101, "Star Sports", "Sports", "English", 201, "Disney", 25, true));

        Tv tv2 = new Tv(2, "Sony", "Bravia", 50, "LED", "4K", 75000, 5,
                new Channel(102, "Discovery", "Education", "English", 301, "Discovery", 20, true));

        Tv tv3 = new Tv(3, "LG", "OLED C2", 48, "OLED", "4K", 90000, 5,
                new Channel(103, "National Geographic", "Documentary", "English", 302, "Disney", 22, true));

        Tv tv4 = new Tv(4, "Panasonic", "Viera", 43, "LED", "Full HD", 45000, 4,
                new Channel(104, "Zee TV", "Entertainment", "Hindi", 101, "Zee", 18, true));

        Tv tv5 = new Tv(5, "OnePlus", "Y Series", 40, "LED", "Full HD", 30000, 4,
                new Channel(105, "Cartoon Network", "Kids", "English", 401, "Warner Bros", 15, true));

        tv1.getChannelDetails();
        tv2.getChannelDetails();
        tv3.getChannelDetails();
        tv4.getChannelDetails();
        tv5.getChannelDetails();
    }
}