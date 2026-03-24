class PetShop {
    String petAccessories[] = new String[20];
    int index;

    public boolean addAccessory(String accessory){
        boolean isAdded = false;

        if(accessory != null && !accessory.isEmpty()){
            if(index < petAccessories.length){
                petAccessories[index] = accessory;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid accessory name");
        }

        return isAdded;
    }

    public void getAccessories(){
        for(String a : petAccessories){
            System.out.println(a);
        }
    }
}