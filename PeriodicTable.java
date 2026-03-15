class PeriodicTable{

	int tableId;
	String tableName;
	String scientist;
	int totalElements;
	String discoveredYear;
	String category;
	double atomicScale;
	int version;

	Element element;

	public void getElementDetails(){

		System.out.println("Table Id: "+this.tableId);
		System.out.println("Table Name: "+this.tableName);
		System.out.println("Scientist: "+this.scientist);
		System.out.println("Total Elements: "+this.totalElements);
		System.out.println("Discovered Year: "+this.discoveredYear);
		System.out.println("Category: "+this.category);
		System.out.println("Atomic Scale: "+this.atomicScale);
		System.out.println("Version: "+this.version);

		this.element.getElementDetails();

		System.out.println("------------------------------------");
	}
}