class Channel{

	int channelId;
	String channelName;
	String category;
	String language;
	int channelNumber;
	String owner;
	double subscriptionPrice;
	boolean hd;

	public void getChannelDetails(){

		System.out.println("Channel Id: "+this.channelId);
		System.out.println("Channel Name: "+this.channelName);
		System.out.println("Category: "+this.category);
		System.out.println("Language: "+this.language);
		System.out.println("Channel Number: "+this.channelNumber);
		System.out.println("Owner: "+this.owner);
		System.out.println("Subscription Price: "+this.subscriptionPrice);
		System.out.println("HD: "+this.hd);
	}
}