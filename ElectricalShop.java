class ElectricalShop {

    public String appliances[] = new String[20];
    int index;

    public boolean addAppliance(String appliance){
        boolean isApplianceAdded = false;

        if(index < appliances.length){
            if(appliance != null){
                appliances[index++] = appliance;
                isApplianceAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isApplianceAdded;
    }

    public void getAppliances(){
        for(String a : appliances){
            System.out.println(a);
        }
    }

    public String getApplianceByIndex(int index){
        String a = null;

        if(index < appliances.length){
            a = appliances[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return a;
    }

    public int getIndexByAppliance(String appliance){
        int i = 0;

        for(String a : appliances){
            System.out.println(a);
            if(appliance == a){
                return i;
            }
            i++;
        }

        return i;
    }
	public boolean createAppliances(String appliances[], int size) {
        boolean isAppliancesCreated = false;

        if (size == this.appliances.length) {
            this.appliances = appliances;
            isAppliancesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isAppliancesCreated;
    }

    public void getAppliancesArray() {
        for (String name : appliances) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
	
	
}