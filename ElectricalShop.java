class ElectricalShop {
    String appliances[] = new String[20];
    int index;

    public boolean addAppliance(String appliance){
        boolean isAdded = false;

        if(appliance != null && !appliance.isEmpty()){
            if(index < appliances.length){
                appliances[index] = appliance;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid appliance name");
        }

        return isAdded;
    }

    public void getAppliances(){
        for(String a : appliances){
            System.out.println(a);
        }
    }
}