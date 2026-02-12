class ProjectorExecutor {
    public static void main(String[] args) {

        boolean ref = Projector.onOrOff();
        System.out.println("The Projector connected is: " + ref);

        int bright;

        bright = Projector.increaseBrightness();
        System.out.println("Brightness: " + bright);
        bright = Projector.increaseBrightness();
        System.out.println("Brightness: " + bright);
        bright = Projector.increaseBrightness();
        System.out.println("Brightness: " + bright);
        bright = Projector.increaseBrightness();
        System.out.println("Brightness: " + bright);
        bright = Projector.increaseBrightness();
        System.out.println("Brightness: " + bright);
        bright = Projector.increaseBrightness();
        System.out.println("Brightness: " + bright);
        bright = Projector.increaseBrightness();
        System.out.println("Brightness: " + bright);
        bright = Projector.increaseBrightness();
        System.out.println("Brightness: " + bright);

        boolean off = Projector.onOrOff();
        System.out.println("The Projector connected is: " + off);
    }
}
