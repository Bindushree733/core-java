class Hardware {

    int hardwareId;
    String motherboard;
    String gpu;
    String powerSupply;
    String cabinet;
    String coolingSystem;
    String keyboard;
    String mouse;

    Hardware(int hardwareId, String motherboard, String gpu,
             String powerSupply, String cabinet, String coolingSystem,
             String keyboard, String mouse) {

        this.hardwareId = hardwareId;
        this.motherboard = motherboard;
        this.gpu = gpu;
        this.powerSupply = powerSupply;
        this.cabinet = cabinet;
        this.coolingSystem = coolingSystem;
        this.keyboard = keyboard;
        this.mouse = mouse;
    }

    public void getHardwareDetails() {

        System.out.println("Hardware Id: " + hardwareId);
        System.out.println("Motherboard: " + motherboard);
        System.out.println("GPU: " + gpu);
        System.out.println("Power Supply: " + powerSupply);
        System.out.println("Cabinet: " + cabinet);
        System.out.println("Cooling System: " + coolingSystem);
        System.out.println("Keyboard: " + keyboard);
        System.out.println("Mouse: " + mouse);
    }
}