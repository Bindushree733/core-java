class Machine{

	int machineId;
	String machineName;
	String machineType;
	String manufacturer;
	String powerSource;
	double cost;
	String capacity;
	String status;

	public void getMachineDetails(){

		System.out.println("Machine Id: "+this.machineId);
		System.out.println("Machine Name: "+this.machineName);
		System.out.println("Machine Type: "+this.machineType);
		System.out.println("Manufacturer: "+this.manufacturer);
		System.out.println("Power Source: "+this.powerSource);
		System.out.println("Cost: "+this.cost);
		System.out.println("Capacity: "+this.capacity);
		System.out.println("Status: "+this.status);
	}
}