class MusicInstrument{

	int instrumentId;
	String instrumentName;
	String type;
	String material;
	String originCountry;
	int weight;
	double price;
	boolean electric;

	public void getMusicInstrumentDetails(){

		System.out.println("Instrument Id: "+this.instrumentId);
		System.out.println("Instrument Name: "+this.instrumentName);
		System.out.println("Type: "+this.type);
		System.out.println("Material: "+this.material);
		System.out.println("Origin Country: "+this.originCountry);
		System.out.println("Weight: "+this.weight);
		System.out.println("Price: "+this.price);
		System.out.println("Electric: "+this.electric);
	}
}