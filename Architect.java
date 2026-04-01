class Architect {

    public String interiorDesignNames[] = new String[11];
    int index;

    public boolean addDesign(String design){
        boolean isDesignAdded = false;

        if(index < interiorDesignNames.length){
            if(design != null){
                interiorDesignNames[index++] = design;
                isDesignAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isDesignAdded;
    }

    public void getDesigns(){
        for(String d : interiorDesignNames){
            System.out.println(d);
        }
    }

    public String getDesignByIndex(int index){
        String d = null;

        if(index < interiorDesignNames.length){
            d = interiorDesignNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return d;
    }

    public int getIndexByDesign(String design){
        int i = 0;

        for(String d : interiorDesignNames){
            System.out.println(d);
            if(design == d){
                return i;
            }
            i++;
        }

        return i;
    }

   
    public boolean updateDesign(String existingDesign, String updatedDesign){
        boolean isUpdated = false;

        if(updatedDesign != null){
            for(int i = 0; i < interiorDesignNames.length; i++){
                if(interiorDesignNames[i] == existingDesign){
                    interiorDesignNames[i] = updatedDesign;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("design not found " + existingDesign);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }


    public boolean deleteDesign(String design){
        boolean isDeleted = false;

        if(design != null){
            for(int i = 0; i < interiorDesignNames.length; i++){

                if(interiorDesignNames[i] == design){

                    for(int j = i; j < interiorDesignNames.length - 1; j++){
                        interiorDesignNames[j] = interiorDesignNames[j + 1];
                    }

                    interiorDesignNames[interiorDesignNames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("design not found " + design);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	public boolean createInteriorDesignNames(String interiorDesignNames[], int size) {
        boolean isInteriorDesignCreated = false;

        if (size == this.interiorDesignNames.length) {
            this.interiorDesignNames = interiorDesignNames;
            isInteriorDesignCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isInteriorDesignCreated;
    }

    public void getInteriorDesignNames() {
        for (String name : interiorDesignNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}