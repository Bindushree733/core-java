class AirCoolerExecutor {
    public static void main(String[] args) {

        boolean ref = AirCooler.onOrOff();
        System.out.println("The AirCooler connected is: " + ref);

        int speed;

        speed = AirCooler.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = AirCooler.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = AirCooler.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = AirCooler.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = AirCooler.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = AirCooler.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = AirCooler.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = AirCooler.increaseSpeed();
        System.out.println("Speed: " + speed);

        boolean off = AirCooler.onOrOff();
        System.out.println("The AirCooler connected is: " + off);
    }
}
