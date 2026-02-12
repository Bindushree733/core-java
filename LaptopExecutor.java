class LaptopExecutor {
    public static void main(String[] args) {

        System.out.println("Main method started...");

        boolean ref = Laptop.onOrOff();
        System.out.println("The Laptop connected is: " + ref);

        int vol;

        vol = Laptop.increaseVolume();
        System.out.println("The current volume is: " + vol);
        vol = Laptop.increaseVolume();
        System.out.println("The current volume is: " + vol);
        vol = Laptop.increaseVolume();
        System.out.println("The current volume is: " + vol);
        vol = Laptop.increaseVolume();
        System.out.println("The current volume is: " + vol);
        vol = Laptop.increaseVolume();
        System.out.println("The current volume is: " + vol);
        vol = Laptop.increaseVolume();
        System.out.println("The current volume is: " + vol);
        vol = Laptop.increaseVolume();
        System.out.println("The current volume is: " + vol);
        vol = Laptop.increaseVolume();
        System.out.println("The current volume is: " + vol);

        vol = Laptop.decreaseVolume();
        System.out.println("The current volume is: " + vol);
        vol = Laptop.decreaseVolume();
        System.out.println("The current volume is: " + vol);

        boolean off = Laptop.onOrOff();
        System.out.println("The Laptop connected is: " + off);

        System.out.println("Main method ended...");
    }
}
