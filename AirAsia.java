class AirAsia {

    public String passengers[] = new String[30];
    int index;

    public boolean addPassenger(String passenger){
        boolean isPassengerAdded = false;

        if(index < passengers.length){
            if(passenger != null){
                passengers[index++] = passenger;
                isPassengerAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isPassengerAdded;
    }

    public void getPassengers(){
        for(String p : passengers){
            System.out.println(p);
        }
    }

    public String getPassengerByIndex(int index){
        String p = null;

        if(index < passengers.length){
            p = passengers[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return p;
    }

    public int getIndexByPassenger(String passenger){
        int i = 0;

        for(String p : passengers){
            System.out.println(p);
            if(passenger == p){
                return i;
            }
            i++;
        }

        return i;
    }

   
    public boolean updatePassenger(String existingPassenger, String updatedPassenger){
        boolean isUpdated = false;

        if(updatedPassenger != null){
            for(int i = 0; i < passengers.length; i++){
                if(passengers[i] == existingPassenger){
                    passengers[i] = updatedPassenger;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("passenger not found " + existingPassenger);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

  
    public boolean deletePassenger(String passenger){
        boolean isDeleted = false;

        if(passenger != null){
            for(int i = 0; i < passengers.length; i++){

                if(passengers[i] == passenger){

                    for(int j = i; j < passengers.length - 1; j++){
                        passengers[j] = passengers[j + 1];
                    }

                    passengers[passengers.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("passenger not found " + passenger);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	
	public boolean createPassengers(String passengers[],int size){
		boolean ispassengersCreated=false;
		if(size==this.passengers.length){
			this.passengers=passengers;
			
			ispassengersCreated=true;
		}
		else{
			System.out.println("size doesent match");
		}
		return ispassengersCreated;
	}
	
	public void getPassengesList(){
		for(String name:passengers){
			if(name!=null && !name.isEmpty()){
				System.out.println(name);
			}
		}
	
	}
	
		
}