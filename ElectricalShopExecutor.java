class ElectricalShopExecutor {
    public static void main(String[] args){

        ElectricalShop shop = new ElectricalShop();

        shop.addAppliance("Fan");
        shop.addAppliance("Air Conditioner");
        shop.addAppliance("Refrigerator");
        shop.addAppliance("Washing Machine");
        shop.addAppliance("Microwave Oven");
        shop.addAppliance("Mixer Grinder");
        shop.addAppliance("Electric Kettle");
        shop.addAppliance("Iron Box");
        shop.addAppliance("Water Heater");
        shop.addAppliance("Toaster");
        shop.addAppliance("Induction Stove");
        shop.addAppliance("Vacuum Cleaner");
        shop.addAppliance("Dishwasher");
        shop.addAppliance("Air Cooler");
        shop.addAppliance("Room Heater");
        shop.addAppliance("Ceiling Light");
        shop.addAppliance("Table Lamp");
        shop.addAppliance("Exhaust Fan");
        shop.addAppliance("Hair Dryer");
        shop.addAppliance("Electric Stove");

        System.out.println("Electrical Appliances List:");
        shop.getAppliances();
    }
}