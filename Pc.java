class Pc{

	int pcId;
	String brand;
	String processor;
	int ram;
	int storage;
	String os;
	double price;
	String type;

	Hardware hardware;

	public void getHardwareDetails(){

		System.out.println("Pc Id: "+this.pcId);
		System.out.println("Brand: "+this.brand);
		System.out.println("Processor: "+this.processor);
		System.out.println("Ram: "+this.ram);
		System.out.println("Storage: "+this.storage);
		System.out.println("Operating System: "+this.os);
		System.out.println("Price: "+this.price);
		System.out.println("Type: "+this.type);

		this.hardware.getHardwareDetails();

		System.out.println("---------------------------------------");
	}
}