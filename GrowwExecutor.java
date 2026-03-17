class GrowwExecutor {

    public static void main(String[] args) {

        Groww g1 = new Groww(1, "Groww", "Lalit Keshre", "Bangalore", 2016,
                40000000, 150000000, 5,
                new Stock(101, "Reliance Industries", "RELIANCE", "Energy", 2800, 1900000000000L, "NSE", true));

        Groww g2 = new Groww(2, "Groww", "Lalit Keshre", "Bangalore", 2016,
                40000000, 150000000, 5,
                new Stock(102, "TCS", "TCS", "IT", 3500, 1300000000000L, "NSE", true));

        Groww g3 = new Groww(3, "Groww", "Lalit Keshre", "Bangalore", 2016,
                40000000, 150000000, 5,
                new Stock(103, "Infosys", "INFY", "IT", 1500, 600000000000L, "NSE", true));

        Groww g4 = new Groww(4, "Groww", "Lalit Keshre", "Bangalore", 2016,
                40000000, 150000000, 5,
                new Stock(104, "HDFC Bank", "HDFCBANK", "Banking", 1600, 1200000000000L, "NSE", true));

        Groww g5 = new Groww(5, "Groww", "Lalit Keshre", "Bangalore", 2016,
                40000000, 150000000, 5,
                new Stock(105, "ICICI Bank", "ICICIBANK", "Banking", 1100, 800000000000L, "NSE", true));

        g1.getStockDetails();
        g2.getStockDetails();
        g3.getStockDetails();
        g4.getStockDetails();
        g5.getStockDetails();
    }
}