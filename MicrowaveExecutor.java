class MicrowaveExecutor {
    public static void main(String[] onOrOff) {

        boolean ref = Microwave.onOrOff();
        System.out.println("The Microwave connected is: " + ref);

        int power;

        power = Microwave.increasePower();
        System.out.println("Power Level: " + power);
        power = Microwave.increasePower();
        System.out.println("Power Level: " + power);
        power = Microwave.increasePower();
        System.out.println("Power Level: " + power);
        power = Microwave.increasePower();
        System.out.println("Power Level: " + power);
        power = Microwave.increasePower();
        System.out.println("Power Level: " + power);
        power = Microwave.increasePower();
        System.out.println("Power Level: " + power);
        power = Microwave.increasePower();
        System.out.println("Power Level: " + power);
        power = Microwave.increasePower();
        System.out.println("Power Level: " + power);

        boolean off = Microwave.onOrOff();
        System.out.println("The Microwave connected is: " + off);
    }
}
