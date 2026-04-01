class Gym {

    public String equipments[] = new String[16];
    int index;

    public boolean addEquipment(String equipment){
        boolean isEquipmentAdded = false;

        if(index < equipments.length){
            if(equipment != null){
                equipments[index++] = equipment;
                isEquipmentAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isEquipmentAdded;
    }

    public void getEquipments(){
        for(String eq : equipments){
            System.out.println(eq);
        }
    }

    public String getEquipmentByIndex(int index){
        String eq = null;

        if(index < equipments.length){
            eq = equipments[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return eq;
    }

    public int getIndexByEquipment(String equipment){
        int i = 0;

        for(String eq : equipments){
            System.out.println(eq);
            if(equipment == eq){
                return i;
            }
            i++;
        }

        return i;
    }
	public boolean createEquipments(String equipments[], int size) {
        boolean isEquipmentsCreated = false;

        if (size == this.equipments.length) {
            this.equipments = equipments;
            isEquipmentsCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isEquipmentsCreated;
    }

    public void getEquipmentNames() {
        for (String name : equipments) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}