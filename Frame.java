class Frame {

    int frameId;
    String frameBrand;
    String frameType;
    String material;
    String color;
    double price;
    String size;
    String shape;

    Frame(int frameId, String frameBrand, String frameType,
          String material, String color, double price,
          String size, String shape) {

        this.frameId = frameId;
        this.frameBrand = frameBrand;
        this.frameType = frameType;
        this.material = material;
        this.color = color;
        this.price = price;
        this.size = size;
        this.shape = shape;
    }

    public void getFrameDetails() {

        System.out.println("Frame Id: " + frameId);
        System.out.println("Frame Brand: " + frameBrand);
        System.out.println("Frame Type: " + frameType);
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
        System.out.println("Size: " + size);
        System.out.println("Shape: " + shape);
    }
}