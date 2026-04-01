class TravelAgency {

    public String places[] = new String[17];
    int index;

    public boolean addPlace(String place){
        boolean isPlaceAdded = false;

        if(index < places.length){
            if(place != null){
                places[index++] = place;
                isPlaceAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isPlaceAdded;
    }

    public void getPlaces(){
        for(String p : places){
            System.out.println(p);
        }
    }

    public String getPlaceByIndex(int index){
        String p = null;

        if(index < places.length){
            p = places[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return p;
    }

    public int getIndexByPlace(String place){
        int i = 0;

        for(String p : places){
            System.out.println(p);
            if(place == p){
                return i;
            }
            i++;
        }

        return i;
    }

   
    public boolean updatePlace(String existingPlace, String updatedPlace){
        boolean isUpdated = false;

        if(updatedPlace != null){
            for(int i = 0; i < places.length; i++){
                if(places[i] == existingPlace){
                    places[i] = updatedPlace;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("place not found " + existingPlace);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

   
    public boolean deletePlace(String place){
        boolean isDeleted = false;

        if(place != null){
            for(int i = 0; i < places.length; i++){

                if(places[i] == place){

                    for(int j = i; j < places.length - 1; j++){
                        places[j] = places[j + 1];
                    }

                    places[places.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("place not found " + place);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	
	public boolean createPlaces(String places[], int size) {
        boolean isPlacesCreated = false;

        if (size == this.places.length) {
            this.places = places;
            isPlacesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isPlacesCreated;
    }

    public void getPlaceNames() {
        for (String name : places) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}