class IronBox {

    static boolean isConnected;

    static boolean onOrOff() {
        if (isConnected == false) {
            isConnected = true;
            System.out.println("The Iron Box is turned ON...");
        } else {
            isConnected = false;
            System.out.println("The Iron Box is turned OFF...");
        }
        return isConnected;
    }
}

