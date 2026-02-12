class MixerGrinderExecutor {
    public static void main(String[] args) {

        boolean ref = MixerGrinder.onOrOff();
        System.out.println("The MixerGrinder connected is: " + ref);

        int speed;

        speed = MixerGrinder.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = MixerGrinder.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = MixerGrinder.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = MixerGrinder.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = MixerGrinder.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = MixerGrinder.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = MixerGrinder.increaseSpeed();
        System.out.println("Speed: " + speed);
        speed = MixerGrinder.increaseSpeed();
        System.out.println("Speed: " + speed);

        boolean off = MixerGrinder.onOrOff();
        System.out.println("The MixerGrinder connected is: " + off);
    }
}
