class PhonePe {

    public String insuranceNames[] = new String[27];
    int index;

    public boolean addInsurance(String insurance){
        boolean isInsuranceAdded = false;

        if(index < insuranceNames.length){
            if(insurance != null){
                insuranceNames[index++] = insurance;
                isInsuranceAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isInsuranceAdded;
    }

    public void getInsurance(){
        for(String ins : insuranceNames){
            System.out.println(ins);
        }
    }

    public String getInsuranceByIndex(int index){
        String ins = null;

        if(index < insuranceNames.length){
            ins = insuranceNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return ins;
    }

    public int getIndexByInsurance(String insurance){
        int i = 0;

        for(String ins : insuranceNames){
            System.out.println(ins);
            if(insurance == ins){
                return i;
            }
            i++;
        }

        return i;
    }

    
    public boolean updateInsurance(String existingInsurance, String updatedInsurance){
        boolean isUpdated = false;

        if(updatedInsurance != null){
            for(int i = 0; i < insuranceNames.length; i++){
                if(insuranceNames[i] == existingInsurance){
                    insuranceNames[i] = updatedInsurance;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("insurance not found " + existingInsurance);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

  
    public boolean deleteInsurance(String insurance){
        boolean isDeleted = false;

        if(insurance != null){
            for(int i = 0; i < insuranceNames.length; i++){

                if(insuranceNames[i] == insurance){

                    for(int j = i; j < insuranceNames.length - 1; j++){
                        insuranceNames[j] = insuranceNames[j + 1];
                    }

                    insuranceNames[insuranceNames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("insurance not found " + insurance);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	
	public boolean createInsuranceNames(String insuranceNames[], int size) {
        boolean isInsuranceNamesCreated = false;

        if (size == this.insuranceNames.length) {
            this.insuranceNames = insuranceNames;
            isInsuranceNamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isInsuranceNamesCreated;
    }

    public void getInsuranceNames() {
        for (String name : insuranceNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}