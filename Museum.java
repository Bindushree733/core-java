class Museum {
    String historicalMonuments[] = new String[16];
    int index;

    public boolean addMonument(String monument){
        boolean isAdded = false;

        if(monument != null && !monument.isEmpty()){
            if(index < historicalMonuments.length){
                historicalMonuments[index] = monument;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid monument name");
        }

        return isAdded;
    }

    public void getMonuments(){
        for(String m : historicalMonuments){
            System.out.println(m);
        }
    }
}