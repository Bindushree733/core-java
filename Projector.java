class Projector {

    static boolean isConnected;
    static int currentBrightness = 3;
    static int maxBrightness = 8;
    static int minBrightness = 0;

    static boolean onOrOff() {
        if(isConnected==false){
            isConnected=true;
            System.out.println("The Projector is turned ON...");
        }else if(isConnected==true){
            isConnected=false;
            System.out.println("The Projector is turned OFF...");
        }
        return isConnected;
    }

    static int increaseBrightness() {
        if(isConnected==true){
            if(currentBrightness < maxBrightness){
                currentBrightness = currentBrightness + 1;
                System.out.println("The current brightness is: " + currentBrightness);
            }else{
                System.out.println("Maximum brightness reached...");
            }
        }else{
            System.out.println("Projector is OFF. Cannot increase brightness.");
        }
        return currentBrightness;
    }

    static int decreaseBrightness() {
        if(isConnected==true){
            if(currentBrightness > minBrightness){
                currentBrightness = currentBrightness - 1;
                System.out.println("The current brightness is: " + currentBrightness);
            }else{
                System.out.println("Minimum brightness reached...");
            }
        }else{
            System.out.println("Projector is OFF. Cannot decrease brightness.");
        }
        return currentBrightness;
    }
}


