class Boggy {

    int boggyId;
    String boggyType;
    int seatCount;
    String color;
    String manufacturer;
    double weight;

    Boggy(int boggyId, String boggyType, int seatCount,
          String color, String manufacturer, double weight) {

        this.boggyId = boggyId;
        this.boggyType = boggyType;
        this.seatCount = seatCount;
        this.color = color;
        this.manufacturer = manufacturer;
        this.weight = weight;
    }

    public void getBoggyDetails() {
        System.out.println("Boggy Id: " + boggyId);
        System.out.println("Boggy Type: " + boggyType);
        System.out.println("Seat Count: " + seatCount);
        System.out.println("Color: " + color);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Weight: " + weight);
    }
}