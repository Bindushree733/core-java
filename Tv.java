class Tv{

	int tvId;
	String brand;
	String model;
	int size;
	String displayType;
	String resolution;
	double price;
	int rating;

	Channel channel;

	public void getChannelDetails(){

		System.out.println("TV Id: "+this.tvId);
		System.out.println("Brand: "+this.brand);
		System.out.println("Model: "+this.model);
		System.out.println("Size: "+this.size);
		System.out.println("Display Type: "+this.displayType);
		System.out.println("Resolution: "+this.resolution);
		System.out.println("Price: "+this.price);
		System.out.println("Rating: "+this.rating);

		this.channel.getChannelDetails();

		System.out.println("------------------------------------");
	}
}