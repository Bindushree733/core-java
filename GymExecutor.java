class GymExecutor {

    public static void main(String[] args){

        Gym gym = new Gym();

        gym.addEquipment("Chest Press Machine");
        gym.addEquipment("Kettlebell");
        gym.addEquipment("Dumbbell");
        gym.addEquipment("Lat Pulldown");
        gym.addEquipment("Barbell");
        gym.addEquipment("Elliptical Trainer");
        gym.addEquipment("Treadmill");
        gym.addEquipment("Bench Press");
        gym.addEquipment("Cable Machine");
        gym.addEquipment("Leg Press");
        gym.addEquipment("Ab Roller");
        gym.addEquipment("Pull-up Bar");
        gym.addEquipment("Smith Machine");
        gym.addEquipment("Resistance Bands");
        gym.addEquipment("Rowing Machine");
        gym.addEquipment("Exercise Bike");

        System.out.println("Gym Equipments List:");
        gym.getEquipments();

        int i = 5;
        String name = gym.getEquipmentByIndex(5);
        System.out.println("the equipment at index " + i + " is " + name);

        String equipment = "Treadmill";
        int index = gym.getIndexByEquipment(equipment);
        System.out.println("the index at " + equipment + " is " + index);
		
		Gym gym1 = new Gym();

        String equipmentList[] = {
            "Treadmill", "Dumbbells", "Barbell", "BenchPress",
            "SquatRack", "PullUpBar", "CableMachine", "LegPress",
            "ExerciseBike", "Elliptical", "Kettlebell", "RowingMachine",
            "SmithMachine", "BattleRope", "MedicineBall", "ResistanceBands"
        };

        gym1.createEquipments(equipmentList, 16);
        gym1.getEquipmentNames();
    }
}