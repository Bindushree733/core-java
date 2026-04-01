class State {

    public String highwayNames[] = new String[9];
    int index;

    public boolean addHighway(String highway){
        boolean isHighwayAdded = false;

        if(index < highwayNames.length){
            if(highway != null){
                highwayNames[index++] = highway;
                isHighwayAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isHighwayAdded;
    }

    public void getHighways(){
        for(String h : highwayNames){
            System.out.println(h);
        }
    }

    public String getHighwayByIndex(int index){
        String h = null;

        if(index < highwayNames.length){
            h = highwayNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return h;
    }

    public int getIndexByHighway(String highway){
        int i = 0;

        for(String h : highwayNames){
            System.out.println(h);
            if(highway == h){
                return i;
            }
            i++;
        }

        return i;
    }

    
    public boolean updateHighway(String existingHighway, String updatedHighway){
        boolean isUpdated = false;

        if(updatedHighway != null){
            for(int i = 0; i < highwayNames.length; i++){
                if(highwayNames[i] == existingHighway){
                    highwayNames[i] = updatedHighway;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("highway not found " + existingHighway);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

    
    public boolean deleteHighway(String highway){
        boolean isDeleted = false;

        if(highway != null){
            for(int i = 0; i < highwayNames.length; i++){

                if(highwayNames[i] == highway){

                    for(int j = i; j < highwayNames.length - 1; j++){
                        highwayNames[j] = highwayNames[j + 1];
                    }

                    highwayNames[highwayNames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("highway not found " + highway);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	
	public boolean createHighwayNames(String highwayNames[], int size) {
        boolean isHighwayNamesCreated = false;

        if (size == this.highwayNames.length) {
            this.highwayNames = highwayNames;
            isHighwayNamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isHighwayNamesCreated;
    }

    public void getHighwayNames() {
        for (String name : highwayNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}