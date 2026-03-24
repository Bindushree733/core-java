class TravelAgency {
    String places[] = new String[17];
    int index;

    public boolean addPlace(String place){
        boolean isAdded = false;

        if(place != null && !place.isEmpty()){
            if(index < places.length){
                places[index] = place;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid place name");
        }

        return isAdded;
    }

    public void getPlaces(){
        for(String p : places){
            System.out.println(p);
        }
    }
}