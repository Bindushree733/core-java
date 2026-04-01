class Universe {

    public String galaxies[] = new String[17];
    int index;

    public boolean addGalaxy(String galaxy){
        boolean isGalaxyAdded = false;

        if(index < galaxies.length){
            if(galaxy != null){
                galaxies[index++] = galaxy;
                isGalaxyAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isGalaxyAdded;
    }

    public void getGalaxies(){
        for(String g : galaxies){
            System.out.println(g);
        }
    }

    public String getGalaxyByIndex(int index){
        String g = null;

        if(index < galaxies.length){
            g = galaxies[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return g;
    }

    public int getIndexByGalaxy(String galaxy){
        int i = 0;

        for(String g : galaxies){
            System.out.println(g);
            if(galaxy == g){
                return i;
            }
            i++;
        }

        return i;
    }

    
    public boolean updateGalaxy(String existingGalaxy, String updatedGalaxy){
        boolean isUpdated = false;

        if(updatedGalaxy != null){
            for(int i = 0; i < galaxies.length; i++){
                if(galaxies[i] == existingGalaxy){
                    galaxies[i] = updatedGalaxy;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("galaxy not found " + existingGalaxy);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

    
    public boolean deleteGalaxy(String galaxy){
        boolean isDeleted = false;

        if(galaxy != null){
            for(int i = 0; i < galaxies.length; i++){

                if(galaxies[i] == galaxy){

                    for(int j = i; j < galaxies.length - 1; j++){
                        galaxies[j] = galaxies[j + 1];
                    }

                    galaxies[galaxies.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("galaxy not found " + galaxy);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	
	public boolean createGalaxies(String galaxies[], int size) {
        boolean isGalaxiesCreated = false;

        if (size == this.galaxies.length) {
            this.galaxies = galaxies;
            isGalaxiesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isGalaxiesCreated;
    }

    public void getGalaxiesNames() {
        for (String name : galaxies) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}