class Frame{

	int frameId;
	String frameBrand;
	String frameType;
	String material;
	String color;
	double price;
	String size;
	String shape;

	public void getFrameDetails(){

		System.out.println("Frame Id: "+this.frameId);
		System.out.println("Frame Brand: "+this.frameBrand);
		System.out.println("Frame Type: "+this.frameType);
		System.out.println("Material: "+this.material);
		System.out.println("Color: "+this.color);
		System.out.println("Price: "+this.price);
		System.out.println("Size: "+this.size);
		System.out.println("Shape: "+this.shape);
	}
}