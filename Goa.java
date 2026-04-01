class Goa {

    public String beachNames[] = new String[19];
    int index;

    public boolean addBeach(String beach){
        boolean isBeachAdded = false;

        if(index < beachNames.length){
            if(beach != null){
                beachNames[index++] = beach;
                isBeachAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isBeachAdded;
    }

    public void getBeaches(){
        for(String b : beachNames){
            System.out.println(b);
        }
    }

    public String getBeachByIndex(int index){
        String b = null;

        if(index < beachNames.length){
            b = beachNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return b;
    }

    public int getIndexByBeach(String beach){
        int i = 0;

        for(String b : beachNames){
            System.out.println(b);
            if(beach == b){
                return i;
            }
            i++;
        }

        return i;
    }

  
    public boolean updateBeach(String existingBeach, String updatedBeach){
        boolean isUpdated = false;

        if(updatedBeach != null){
            for(int i = 0; i < beachNames.length; i++){
                if(beachNames[i] == existingBeach){
                    beachNames[i] = updatedBeach;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("beach not found " + existingBeach);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

    
    public boolean deleteBeach(String beach){
        boolean isDeleted = false;

        if(beach != null){
            for(int i = 0; i < beachNames.length; i++){

                if(beachNames[i] == beach){

                    for(int j = i; j < beachNames.length - 1; j++){
                        beachNames[j] = beachNames[j + 1];
                    }

                    beachNames[beachNames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("beach not found " + beach);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	public boolean createBeachNames(String beachNames[], int size) {
        boolean isBeachNamesCreated = false;

        if (size == this.beachNames.length) {
            this.beachNames = beachNames;
            isBeachNamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isBeachNamesCreated;
    }

    public void getBeachNames() {
        for (String name : beachNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}