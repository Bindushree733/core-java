class PetShop {

    public String petAccessories[] = new String[20];
    int index;

    public boolean addAccessory(String accessory){
        boolean isAccessoryAdded = false;

        if(index < petAccessories.length){
            if(accessory != null){
                petAccessories[index++] = accessory;
                isAccessoryAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isAccessoryAdded;
    }

    public void getAccessories(){
        for(String a : petAccessories){
            System.out.println(a);
        }
    }

    public String getAccessoryByIndex(int index){
        String a = null;

        if(index < petAccessories.length){
            a = petAccessories[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return a;
    }

    public int getIndexByAccessory(String accessory){
        int i = 0;

        for(String a : petAccessories){
            System.out.println(a);
            if(accessory == a){
                return i;
            }
            i++;
        }

        return i;
    }

  
    public boolean updateAccessory(String existingAccessory, String updatedAccessory){
        boolean isUpdated = false;

        if(updatedAccessory != null){
            for(int i = 0; i < petAccessories.length; i++){
                if(petAccessories[i] == existingAccessory){
                    petAccessories[i] = updatedAccessory;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("accessory not found " + existingAccessory);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

  
    public boolean deleteAccessory(String accessory){
        boolean isDeleted = false;

        if(accessory != null){
            for(int i = 0; i < petAccessories.length; i++){

                if(petAccessories[i] == accessory){

                    for(int j = i; j < petAccessories.length - 1; j++){
                        petAccessories[j] = petAccessories[j + 1];
                    }

                    petAccessories[petAccessories.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("accessory not found " + accessory);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	public boolean createPetAccessories(String petAccessories[], int size) {
        boolean isPetAccessoriesCreated = false;

        if (size == this.petAccessories.length) {
            this.petAccessories = petAccessories;
            isPetAccessoriesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isPetAccessoriesCreated;
    }

    public void getPetAccessories() {
        for (String name : petAccessories) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}