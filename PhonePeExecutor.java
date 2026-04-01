class PhonePeExecutor {

    public static void main(String[] args){

        PhonePe phonepe = new PhonePe();

        phonepe.addInsurance("Education Insurance");
        phonepe.addInsurance("Term Insurance");
        phonepe.addInsurance("Health Insurance");
        phonepe.addInsurance("Life Insurance");
        phonepe.addInsurance("Car Insurance");
        phonepe.addInsurance("Retirement Plan");
        phonepe.addInsurance("Travel Insurance");
        phonepe.addInsurance("Home Insurance");
        phonepe.addInsurance("Accident Insurance");
        phonepe.addInsurance("Group Insurance");
        phonepe.addInsurance("Family Health Plan");
        phonepe.addInsurance("Senior Citizen Plan");
        phonepe.addInsurance("Child Insurance Plan");
        phonepe.addInsurance("Endowment Plan");
        phonepe.addInsurance("Bike Insurance");
        phonepe.addInsurance("Personal Accident Cover");
        phonepe.addInsurance("Crop Insurance");
        phonepe.addInsurance("Fire Insurance");
        phonepe.addInsurance("Critical Illness Plan");
        phonepe.addInsurance("Property Insurance");
        phonepe.addInsurance("Business Insurance");
        phonepe.addInsurance("ULIP Plan");
        phonepe.addInsurance("Money Back Policy");
        phonepe.addInsurance("Gadget Insurance");
        phonepe.addInsurance("Dental Insurance");
        phonepe.addInsurance("Pet Insurance");

        System.out.println("Insurance List:");
        phonepe.getInsurance();

        int i = 5;
        String name = phonepe.getInsuranceByIndex(i);
        System.out.println("the insurance at index " + i + " is " + name);

        String insurance = "Pet Insurance";
        int index = phonepe.getIndexByInsurance(insurance);
        System.out.println("the index at " + insurance + " is " + index);

     
        boolean updated = phonepe.updateInsurance("Pet Insurance", "Premium Pet Insurance");
        System.out.println("Insurance updated: " + updated);

     
        boolean deleted = phonepe.deleteInsurance("Car Insurance");
        System.out.println("Insurance deleted: " + deleted);

     
        System.out.println("Final Insurance List:");
        phonepe.getInsurance();
		
		PhonePe phonePe1 = new PhonePe();

        String insurances[] = {
            "HealthInsurance", "LifeInsurance", "CarInsurance", "BikeInsurance", "TravelInsurance",
            "HomeInsurance", "TermInsurance", "AccidentInsurance", "CriticalIllnessInsurance",
            "FamilyHealthInsurance", "SeniorCitizenInsurance", "ChildInsurance", "ULIPPlan",
            "EndowmentPlan", "PensionPlan", "CropInsurance", "FireInsurance",
            "MarineInsurance", "BurglaryInsurance", "LiabilityInsurance",
            "GroupHealthInsurance", "PersonalLoanProtection", "IncomeProtection",
            "PetInsurance", "DeviceInsurance", "GadgetInsurance", "DentalInsurance"
        };

        phonePe1.createInsuranceNames(insurances, 27);
        phonePe1.getInsuranceNames();
    }
}