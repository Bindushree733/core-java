class Hardware{

	int hardwareId;
	String motherboard;
	String gpu;
	String powerSupply;
	String cabinet;
	String coolingSystem;
	String keyboard;
	String mouse;

	public void getHardwareDetails(){

		System.out.println("Hardware Id: "+this.hardwareId);
		System.out.println("Motherboard: "+this.motherboard);
		System.out.println("GPU: "+this.gpu);
		System.out.println("Power Supply: "+this.powerSupply);
		System.out.println("Cabinet: "+this.cabinet);
		System.out.println("Cooling System: "+this.coolingSystem);
		System.out.println("Keyboard: "+this.keyboard);
		System.out.println("Mouse: "+this.mouse);
	}
}