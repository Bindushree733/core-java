class AirAsia {
    String passengers[] = new String[30];
    int index;

    public boolean addPassenger(String passenger){
        boolean isAdded = false;

        if(passenger != null && !passenger.isEmpty()){
            if(index < passengers.length){
                passengers[index] = passenger;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid passenger name");
        }

        return isAdded;
    }

    public void getPassengers(){
        for(String p : passengers){
            System.out.println(p);
        }
    }
}