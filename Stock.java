class Stock {

    int stockId;
    String companyName;
    String symbol;
    String sector;
    double price;
    long marketCap;
    String exchange;
    boolean blueChip;

    Stock(int stockId, String companyName, String symbol,
          String sector, double price, long marketCap,
          String exchange, boolean blueChip) {

        this.stockId = stockId;
        this.companyName = companyName;
        this.symbol = symbol;
        this.sector = sector;
        this.price = price;
        this.marketCap = marketCap;
        this.exchange = exchange;
        this.blueChip = blueChip;
    }

    public void getStockDetails() {

        System.out.println("Stock Id: " + stockId);
        System.out.println("Company Name: " + companyName);
        System.out.println("Symbol: " + symbol);
        System.out.println("Sector: " + sector);
        System.out.println("Price: " + price);
        System.out.println("Market Cap: " + marketCap);
        System.out.println("Exchange: " + exchange);
        System.out.println("Blue Chip: " + blueChip);
    }
}