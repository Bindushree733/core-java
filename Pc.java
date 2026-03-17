class Pc {

    int pcId;
    String brand;
    String processor;
    int ram;
    int storage;
    String os;
    double price;
    String type;

    Hardware hardware;

    Pc(int pcId, String brand, String processor, int ram, int storage,
       String os, double price, String type, Hardware hardware) {

        this.pcId = pcId;
        this.brand = brand;
        this.processor = processor;
        this.ram = ram;
        this.storage = storage;
        this.os = os;
        this.price = price;
        this.type = type;
        this.hardware = hardware;
    }

    public void getHardwareDetails() {

        System.out.println("Pc Id: " + pcId);
        System.out.println("Brand: " + brand);
        System.out.println("Processor: " + processor);
        System.out.println("Ram: " + ram);
        System.out.println("Storage: " + storage);
        System.out.println("Operating System: " + os);
        System.out.println("Price: " + price);
        System.out.println("Type: " + type);

        hardware.getHardwareDetails();

        System.out.println("---------------------------------------");
    }
}