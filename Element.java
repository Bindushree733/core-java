class Element{

	int elementId;
	String elementName;
	String symbol;
	int atomicNumber;
	double atomicWeight;
	String state;
	String group;
	boolean metal;

	public void getElementDetails(){

		System.out.println("Element Id: "+this.elementId);
		System.out.println("Element Name: "+this.elementName);
		System.out.println("Symbol: "+this.symbol);
		System.out.println("Atomic Number: "+this.atomicNumber);
		System.out.println("Atomic Weight: "+this.atomicWeight);
		System.out.println("State: "+this.state);
		System.out.println("Group: "+this.group);
		System.out.println("Metal: "+this.metal);
	}
}