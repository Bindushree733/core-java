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
    }
}