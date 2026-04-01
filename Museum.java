class Museum {

    public String historicalMonuments[] = new String[16];
    int index;

    public boolean addMonument(String monument){
        boolean isMonumentAdded = false;

        if(index < historicalMonuments.length){
            if(monument != null){
                historicalMonuments[index++] = monument;
                isMonumentAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isMonumentAdded;
    }

    public void getMonuments(){
        for(String m : historicalMonuments){
            System.out.println(m);
        }
    }

    public String getMonumentByIndex(int index){
        String m = null;

        if(index < historicalMonuments.length){
            m = historicalMonuments[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return m;
    }

    public int getIndexByMonument(String monument){
        int i = 0;

        for(String m : historicalMonuments){
            System.out.println(m);
            if(monument == m){
                return i;
            }
            i++;
        }

        return i;
    }

    
    public boolean updateMonument(String existingMonument, String updatedMonument){
        boolean isUpdated = false;

        if(updatedMonument != null){
            for(int i = 0; i < historicalMonuments.length; i++){
                if(historicalMonuments[i] == existingMonument){
                    historicalMonuments[i] = updatedMonument;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("monument not found " + existingMonument);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

  
    public boolean deleteMonument(String monument){
        boolean isDeleted = false;

        if(monument != null){
            for(int i = 0; i < historicalMonuments.length; i++){

                if(historicalMonuments[i] == monument){

                    for(int j = i; j < historicalMonuments.length - 1; j++){
                        historicalMonuments[j] = historicalMonuments[j + 1];
                    }

                    historicalMonuments[historicalMonuments.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("monument not found " + monument);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	public boolean createHistoricalMonuments(String historicalMonuments[], int size) {
        boolean isMonumentsCreated = false;

        if (size == this.historicalMonuments.length) {
            this.historicalMonuments = historicalMonuments;
            isMonumentsCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isMonumentsCreated;
    }

    public void getHistoricalMonuments() {
        for (String name : historicalMonuments) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}