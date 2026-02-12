class Microwave {

    static boolean isConnected;
    static int currentPower = 1;
    static int maxPower = 5;
    static int minPower = 1;

    static boolean onOrOff() {
        if(isConnected==false){
            isConnected=true;
            System.out.println("The Microwave is turned ON...");
        }else if(isConnected==true){
            isConnected=false;
            System.out.println("The Microwave is turned OFF...");
        }
        return isConnected;
    }

    static int increasePower() {
        if(isConnected==true){
            if(currentPower < maxPower){
                currentPower = currentPower + 1;
                System.out.println("The current power level is: " + currentPower);
            }else{
                System.out.println("Maximum power level reached...");
            }
        }else{
            System.out.println("Microwave is OFF. Cannot increase power.");
        }
        return currentPower;
    }

    static int decreasePower() {
        if(isConnected==true){
            if(currentPower > minPower){
                currentPower = currentPower - 1;
                System.out.println("The current power level is: " + currentPower);
            }else{
                System.out.println("Minimum power level reached...");
            }
        }else{
            System.out.println("Microwave is OFF. Cannot decrease power.");
        }
        return currentPower;
    }
}
