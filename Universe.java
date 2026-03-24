class Universe {
    String galaxies[] = new String[17];
    int index;

    public boolean addGalaxy(String galaxy){
        boolean isAdded = false;

        if(galaxy != null && !galaxy.isEmpty()){
            if(index < galaxies.length){
                galaxies[index] = galaxy;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid galaxy name");
        }

        return isAdded;
    }

    public void getGalaxies(){
        for(String g : galaxies){
            System.out.println(g);
        }
    }
}