class Architect {
    String interiorDesignNames[] = new String[11];
    int index;

    public boolean addDesign(String design){
        boolean isAdded = false;

        if(design != null && !design.isEmpty()){
            if(index < interiorDesignNames.length){
                interiorDesignNames[index] = design;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid design name");
        }

        return isAdded;
    }

    public void getDesigns(){
        for(String d : interiorDesignNames){
            System.out.println(d);
        }
    }
}