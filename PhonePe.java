class PhonePe {
    String insuranceNames[] = new String[27];
    int index;

    public boolean addInsurance(String insurance){
        boolean isAdded = false;

        if(insurance != null && !insurance.isEmpty()){
            if(index < insuranceNames.length){
                insuranceNames[index] = insurance;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid insurance name");
        }

        return isAdded;
    }

    public void getInsurance(){
        for(String ins : insuranceNames){
            System.out.println(ins);
        }
    }
}