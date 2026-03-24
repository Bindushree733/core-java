class Gym {
    String equipments[] = new String[16];
    int index;

    public boolean addEquipment(String equipment){
        boolean isAdded = false;

        if(equipment != null && !equipment.isEmpty()){
            if(index < equipments.length){
                equipments[index] = equipment;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid equipment name");
        }

        return isAdded;
    }

    public void getEquipments(){
        for(String eq : equipments){
            System.out.println(eq);
        }
    }
}