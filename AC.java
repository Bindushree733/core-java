class AC {

    static boolean isConnected;
    static int currentTemperature = 24;
    static int maxTemperature = 30;
    static int minTemperature = 16;

    static boolean onOrOff() {
        if(isConnected==false){
            isConnected=true;
            System.out.println("The AC is turned ON...");
        }else if(isConnected==true){
            isConnected=false;
            System.out.println("The AC is turned OFF...");
        }
        return isConnected;
    }

    static int increaseTemperature() {
        if(isConnected==true){
            if(currentTemperature < maxTemperature){
                currentTemperature = currentTemperature + 1;
                System.out.println("The current temperature is: " + currentTemperature);
            }else{
                System.out.println("Maximum temperature reached...");
            }
        }else{
            System.out.println("AC is OFF. Cannot increase temperature.");
        }
        return currentTemperature;
    }

    static int decreaseTemperature() {
        if(isConnected==true){
            if(currentTemperature > minTemperature){
                currentTemperature = currentTemperature - 1;
                System.out.println("The current temperature is: " + currentTemperature);
            }else{
                System.out.println("Minimum temperature reached...");
            }
        }else{
            System.out.println("AC is OFF. Cannot decrease temperature.");
        }
        return currentTemperature;
    }
}
