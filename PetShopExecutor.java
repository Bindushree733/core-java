class PetShopExecutor {

    public static void main(String[] args){

        PetShop shop = new PetShop();

        shop.addAccessory("Dog Collar");
        shop.addAccessory("Dog Leash");
        shop.addAccessory("Pet Food Bowl");
        shop.addAccessory("Water Dispenser");
        shop.addAccessory("Pet Bed");
        shop.addAccessory("Cat Litter Box");
        shop.addAccessory("Scratching Post");
        shop.addAccessory("Pet Shampoo");
        shop.addAccessory("Pet Comb");
        shop.addAccessory("Pet Nail Clipper");
        shop.addAccessory("Pet Toys");
        shop.addAccessory("Chew Bones");
        shop.addAccessory("Pet Carrier");
        shop.addAccessory("Pet Blanket");
        shop.addAccessory("Aquarium Tank");
        shop.addAccessory("Fish Food");
        shop.addAccessory("Bird Cage");
        shop.addAccessory("Bird Feeder");
        shop.addAccessory("Hamster Wheel");
        shop.addAccessory("Pet Training Pads");

        System.out.println("Pet Accessories List:");
        shop.getAccessories();

        int i = 3;
        String name = shop.getAccessoryByIndex(i);
        System.out.println("the accessory at index " + i + " is " + name);

        String accessory = "Dog Collar";
        int index = shop.getIndexByAccessory(accessory);
        System.out.println("the index at " + accessory + " is " + index);

        
        boolean updated = shop.updateAccessory("Dog Collar", "Premium Dog Collar");
        System.out.println("Accessory updated: " + updated);

        
        boolean deleted = shop.deleteAccessory("Pet Bed");
        System.out.println("Accessory deleted: " + deleted);

     
        System.out.println("Final Accessories List:");
        shop.getAccessories();
		
		PetShop petShop1 = new PetShop();

        String accessories[] = {
            "DogFood", "CatFood", "Leash", "Collar", "PetBed",
            "FoodBowl", "WaterBowl", "PetShampoo", "GroomingBrush", "NailCutter",
            "PetToys", "BirdCage", "FishTank", "AquariumFilter", "PetCarrier",
            "TrainingPads", "PetClothes", "ChewBone", "PetBlanket", "LitterBox"
        };

        petShop1.createPetAccessories(accessories, 20);
        petShop1.getPetAccessories();
    }
}