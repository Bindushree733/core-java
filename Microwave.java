class Microwave{

    static boolean isConnected;

    static boolean onOrOff(){
        if(isConnected==false){
            isConnected=true;
            System.out.println("the Microwave is Turned on...");
        }else if (isConnected==true){
            isConnected=false;
            System.out.println("the Microwave is turned off...");
        }
        return isConnected;
    }
}


