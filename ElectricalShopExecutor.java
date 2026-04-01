class ElectricalShopExecutor {

    public static void main(String[] args){

        ElectricalShop shop = new ElectricalShop();

        shop.addAppliance("Iron Box");
        shop.addAppliance("Fan");
        shop.addAppliance("Air Conditioner");
        shop.addAppliance("Refrigerator");
        shop.addAppliance("Washing Machine");
        shop.addAppliance("Microwave Oven");
        shop.addAppliance("Mixer Grinder");
        shop.addAppliance("Toaster");
        shop.addAppliance("Vacuum Cleaner");
        shop.addAppliance("Water Heater");
        shop.addAppliance("Room Heater");
        shop.addAppliance("Induction Stove");
        shop.addAppliance("Ceiling Light");
        shop.addAppliance("Dishwasher");
        shop.addAppliance("Air Cooler");
        shop.addAppliance("Exhaust Fan");
        shop.addAppliance("Electric Kettle");
        shop.addAppliance("Table Lamp");
        shop.addAppliance("Electric Stove");
        shop.addAppliance("Hair Dryer");

        System.out.println("Electrical Appliances List:");
        shop.getAppliances();

        int i = 4;
        String name = shop.getApplianceByIndex(4);
        System.out.println("the appliance at index " + i + " is " + name);

        String appliance = "Fan";
        int index = shop.getIndexByAppliance(appliance);
        System.out.println("the index at " + appliance + " is " + index);
		
		ElectricalShop shop1 = new ElectricalShop();

        String appliancesList[] = {
            "Fan", "Light", "Heater", "Cooler", "AirConditioner",
            "Refrigerator", "WashingMachine", "Microwave", "IronBox", "Mixer",
            "Grinder", "Toaster", "InductionStove", "WaterHeater", "ExhaustFan",
            "TableFan", "CeilingFan", "LEDTV", "VacuumCleaner", "Dishwasher"
        };

        shop1.createAppliances(appliancesList, 20);
        shop1.getAppliancesArray();
    }
}