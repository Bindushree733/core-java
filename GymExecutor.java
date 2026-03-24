class GymExecutor {
    public static void main(String[] args){

        Gym gym = new Gym();

        gym.addEquipment("Dumbbell");
        gym.addEquipment("Barbell");
        gym.addEquipment("Treadmill");
        gym.addEquipment("Bench Press");
        gym.addEquipment("Leg Press");
        gym.addEquipment("Lat Pulldown");
        gym.addEquipment("Cable Machine");
        gym.addEquipment("Smith Machine");
        gym.addEquipment("Kettlebell");
        gym.addEquipment("Rowing Machine");
        gym.addEquipment("Elliptical Trainer");
        gym.addEquipment("Pull-up Bar");
        gym.addEquipment("Chest Press Machine");
        gym.addEquipment("Ab Roller");
        gym.addEquipment("Exercise Bike");
        gym.addEquipment("Resistance Bands");

        System.out.println("Gym Equipments List:");
        gym.getEquipments();
    }
}