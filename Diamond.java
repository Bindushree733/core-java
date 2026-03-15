class Diamond{

	int diamondId;
	String diamondName;
	double carat;
	String color;
	String clarity;
	String originCountry;
	double price;
	boolean rare;

	public void getDiamondDetails(){

		System.out.println("Diamond Id: "+this.diamondId);
		System.out.println("Diamond Name: "+this.diamondName);
		System.out.println("Carat: "+this.carat);
		System.out.println("Color: "+this.color);
		System.out.println("Clarity: "+this.clarity);
		System.out.println("Origin Country: "+this.originCountry);
		System.out.println("Price: "+this.price);
		System.out.println("Rare: "+this.rare);
	}
}