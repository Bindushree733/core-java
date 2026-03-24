class State {
    String highwayNames[] = new String[9];
    int index;

    public boolean addHighway(String highway){
        boolean isAdded = false;

        if(highway != null && !highway.isEmpty()){
            if(index < highwayNames.length){
                highwayNames[index] = highway;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid highway name");
        }

        return isAdded;
    }

    public void getHighways(){
        for(String h : highwayNames){
            System.out.println(h);
        }
    }
}