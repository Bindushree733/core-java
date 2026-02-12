class Camera {

    static boolean isConnected;
    static int currentZoom = 1;
    static int maxZoom = 5;
    static int minZoom = 1;

    static boolean onOrOff() {
        if(isConnected==false){
            isConnected=true;
            System.out.println("The Camera is turned ON...");
        }else if(isConnected==true){
            isConnected=false;
            System.out.println("The Camera is turned OFF...");
        }
        return isConnected;
    }

    static int increaseZoom() {
        if(isConnected==true){
            if(currentZoom < maxZoom){
                currentZoom = currentZoom + 1;
                System.out.println("The current zoom level is: " + currentZoom);
            }else{
                System.out.println("Maximum zoom level reached...");
            }
        }else{
            System.out.println("Camera is OFF. Cannot increase zoom.");
        }
        return currentZoom;
    }

    static int decreaseZoom() {
        if(isConnected==true){
            if(currentZoom > minZoom){
                currentZoom = currentZoom - 1;
                System.out.println("The current zoom level is: " + currentZoom);
            }else{
                System.out.println("Minimum zoom level reached...");
            }
        }else{
            System.out.println("Camera is OFF. Cannot decrease zoom.");
        }
        return currentZoom;
    }
}



