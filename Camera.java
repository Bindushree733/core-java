class Camera{

    static boolean isConnected;

    static boolean onOrOff(){
        if(isConnected==false){
            isConnected=true;
            System.out.println("the Camera is Turned on...");
        }else if (isConnected==true){
            isConnected=false;
            System.out.println("the Camera is turned off...");
        }
        return isConnected;
    }
}


