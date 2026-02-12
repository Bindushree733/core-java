class Printer {

    static boolean isConnected;
    static int currentQuality = 1;
    static int maxQuality = 5;
    static int minQuality = 1;

    static boolean onOrOff() {
        if(isConnected==false){
            isConnected=true;
            System.out.println("The Printer is turned ON...");
        }else if(isConnected==true){
            isConnected=false;
            System.out.println("The Printer is turned OFF...");
        }
        return isConnected;
    }

    static int increaseQuality() {
        if(isConnected==true){
            if(currentQuality < maxQuality){
                currentQuality = currentQuality + 1;
                System.out.println("The current print quality is: " + currentQuality);
            }else{
                System.out.println("Maximum print quality reached...");
            }
        }else{
            System.out.println("Printer is OFF. Cannot increase quality.");
        }
        return currentQuality;
    }

    static int decreaseQuality() {
        if(isConnected==true){
            if(currentQuality > minQuality){
                currentQuality = currentQuality - 1;
                System.out.println("The current print quality is: " + currentQuality);
            }else{
                System.out.println("Minimum print quality reached...");
            }
        }else{
            System.out.println("Printer is OFF. Cannot decrease quality.");
        }
        return currentQuality;
    }
}


