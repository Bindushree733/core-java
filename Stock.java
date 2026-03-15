class Stock{

	int stockId;
	String companyName;
	String symbol;
	String sector;
	double price;
	long marketCap;
	String exchange;
	boolean blueChip;

	public void getStockDetails(){

		System.out.println("Stock Id: "+this.stockId);
		System.out.println("Company Name: "+this.companyName);
		System.out.println("Symbol: "+this.symbol);
		System.out.println("Sector: "+this.sector);
		System.out.println("Price: "+this.price);
		System.out.println("Market Cap: "+this.marketCap);
		System.out.println("Exchange: "+this.exchange);
		System.out.println("Blue Chip: "+this.blueChip);
	}
}