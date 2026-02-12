class Speaker {

    static boolean isConnected;
    static int currentVolume;
    static int maxValue = 8;
    static int minValue = 0;

    static boolean onOrOff() {
        if (isConnected == false) {
            isConnected = true;
            System.out.println("The speaker is turned ON...");
        } else if (isConnected == true) {
            isConnected = false;
            System.out.println("The speaker is turned OFF...");
        }
        return isConnected;
    }

    public static int increaseVolume() {
        System.out.println("Increase volume is invoked...");
        System.out.println("No of args: " + 0);

        if (isConnected == true) {
            if (currentVolume < maxValue) {
                currentVolume = currentVolume + 1;
                System.out.println("The current volume is " + currentVolume);
            } else {
                System.out.println("Max volume reached");
            }
        } else {
            System.out.println("The speaker is OFF");
        }

        return currentVolume;
    }

    public static int decreaseVolume() {
        System.out.println("Decrease volume is invoked...");
        System.out.println("No of args: " + 0);

        if (isConnected == true) {
            if (currentVolume > minValue) {
                currentVolume = currentVolume - 1;
                System.out.println("The current volume is " + currentVolume);
            } else {
                System.out.println("Min volume reached");
            }
        } else {
            System.out.println("The speaker is OFF");
        }

        return currentVolume;
    }
}
