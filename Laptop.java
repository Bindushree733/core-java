class Laptop{
    static boolean isConnected;

    static boolean onOrOff(){
        if(isConnected==false){
            isConnected=true;
            System.out.println("the Laptop is Turned on...");
        }else if (isConnected==true){
            isConnected=false;
            System.out.println("the Laptop is turned off...");
        }
        return isConnected;
    }
}
