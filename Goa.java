class Goa {
    String beachNames[] = new String[19];
    int index;

    public boolean addBeach(String beach){
        boolean isAdded = false;

        if(beach != null && !beach.isEmpty()){
            if(index < beachNames.length){
                beachNames[index] = beach;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid beach name");
        }

        return isAdded;
    }

    public void getBeaches(){
        for(String b : beachNames){
            System.out.println(b);
        }
    }
}