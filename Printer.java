class Printer{

    static boolean isConnected;

    static boolean onOrOff(){
        if(isConnected==false){
            isConnected=true;
            System.out.println("the Printer is Turned on...");
        }else if (isConnected==true){
            isConnected=false;
            System.out.println("the Printer is turned off...");
        }
        return isConnected;
    }
}


