class Laptop {

    static boolean isConnected;
    static int currentVolume;
    static int maxValue = 8;
    static int minValue = 0;

    static boolean onOrOff() {
        if (isConnected == false) {
            isConnected = true;
            System.out.println("The Laptop is turned ON...");
        } else if (isConnected == true) {
            isConnected = false;
            System.out.println("The Laptop is turned OFF...");
        }
        return isConnected;
    }

    static int increaseVolume() {
        if (isConnected == true) {
            if (currentVolume < maxValue) {
                currentVolume = currentVolume + 1;
                System.out.println("The current volume is: " + currentVolume);
            } else {
                System.out.println("Maximum volume reached...");
            }
        } else {
            System.out.println("Laptop is OFF. Cannot increase volume.");
        }
        return currentVolume;
    }

    static int decreaseVolume() {
        if (isConnected == true) {
            if (currentVolume > minValue) {
                currentVolume = currentVolume - 1;
                System.out.println("The current volume is: " + currentVolume);
            } else {
                System.out.println("Minimum volume reached...");
            }
        } else {
            System.out.println("Laptop is OFF. Cannot decrease volume.");
        }
        return currentVolume;
    }
}
