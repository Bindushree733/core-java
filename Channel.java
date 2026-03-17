class Channel {

    int channelId;
    String channelName;
    String category;
    String language;
    int channelNumber;
    String owner;
    double subscriptionPrice;
    boolean hd;

    Channel(int channelId, String channelName, String category,
            String language, int channelNumber, String owner,
            double subscriptionPrice, boolean hd) {

        this.channelId = channelId;
        this.channelName = channelName;
        this.category = category;
        this.language = language;
        this.channelNumber = channelNumber;
        this.owner = owner;
        this.subscriptionPrice = subscriptionPrice;
        this.hd = hd;
    }

    public void getChannelDetails() {

        System.out.println("Channel Id: " + channelId);
        System.out.println("Channel Name: " + channelName);
        System.out.println("Category: " + category);
        System.out.println("Language: " + language);
        System.out.println("Channel Number: " + channelNumber);
        System.out.println("Owner: " + owner);
        System.out.println("Subscription Price: " + subscriptionPrice);
        System.out.println("HD: " + hd);
    }
}