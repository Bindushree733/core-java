class MixerGrinder {

    static boolean isConnected;
    static int currentSpeed = 1;
    static int maxSpeed = 5;
    static int minSpeed = 1;

    static boolean onOrOff() {
        if(isConnected==false){
            isConnected=true;
            System.out.println("The MixerGrinder is turned ON...");
        }else if(isConnected==true){
            isConnected=false;
            System.out.println("The MixerGrinder is turned OFF...");
        }
        return isConnected;
    }

    static int increaseSpeed() {
        if(isConnected==true){
            if(currentSpeed < maxSpeed){
                currentSpeed = currentSpeed + 1;
                System.out.println("The current speed is: " + currentSpeed);
            }else{
                System.out.println("Maximum speed reached...");
            }
        }else{
            System.out.println("MixerGrinder is OFF. Cannot increase speed.");
        }
        return currentSpeed;
    }

    static int decreaseSpeed() {
        if(isConnected==true){
            if(currentSpeed > minSpeed){
                currentSpeed = currentSpeed - 1;
                System.out.println("The current speed is: " + currentSpeed);
            }else{
                System.out.println("Minimum speed reached...");
            }
        }else{
            System.out.println("MixerGrinder is OFF. Cannot decrease speed.");
        }
        return currentSpeed;
    }
}
