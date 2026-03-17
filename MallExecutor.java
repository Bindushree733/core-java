class MallExecutor {

    public static void main(String[] args) {

        Mall m1 = new Mall(1, "Orion Mall", "Bangalore", 5, "Prestige", 5000000,
                new Shop(101, "Nike", "Sports", "Nike", 10, 100000));

        Mall m2 = new Mall(2, "Forum Mall", "Bangalore", 4, "Forum Group", 4200000,
                new Shop(102, "Adidas", "Sports", "Adidas", 8, 90000));

        Mall m3 = new Mall(3, "Garuda Mall", "Bangalore", 6, "Garuda Group", 4500000,
                new Shop(103, "Puma", "Sports", "Puma", 9, 85000));

        Mall m4 = new Mall(4, "UB City", "Bangalore", 7, "UB Group", 7000000,
                new Shop(104, "Zara", "Fashion", "Zara", 12, 150000));

        Mall m5 = new Mall(5, "Phoenix Mall", "Mumbai", 8, "Phoenix Group", 8000000,
                new Shop(105, "H&M", "Fashion", "H&M", 11, 140000));

        m1.getShopDetails();
        m2.getShopDetails();
        m3.getShopDetails();
        m4.getShopDetails();
        m5.getShopDetails();
    }
}