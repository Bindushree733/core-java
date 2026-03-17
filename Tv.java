class Tv {

    int tvId;
    String brand;
    String model;
    int size;
    String displayType;
    String resolution;
    double price;
    int rating;

    Channel channel;

    Tv(int tvId, String brand, String model,
       int size, String displayType, String resolution,
       double price, int rating, Channel channel) {

        this.tvId = tvId;
        this.brand = brand;
        this.model = model;
        this.size = size;
        this.displayType = displayType;
        this.resolution = resolution;
        this.price = price;
        this.rating = rating;
        this.channel = channel;
    }

    public void getChannelDetails() {

        System.out.println("TV Id: " + tvId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Size: " + size);
        System.out.println("Display Type: " + displayType);
        System.out.println("Resolution: " + resolution);
        System.out.println("Price: " + price);
        System.out.println("Rating: " + rating);

        channel.getChannelDetails();

        System.out.println("------------------------------------");
    }
}