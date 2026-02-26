class Elevator {

 
    static String buildingName;
    static int elevatorNumber;
    static int capacity;         
    static int currentFloor;
    static int maxFloor;
    static boolean isWorking;
    static String company;


    public static boolean validateElevator(String bName, int eNumber,
                                           int cap, int currFloor,
                                           int maxFlr, boolean working,
                                           String comp) {

     
        buildingName = null;
        elevatorNumber = 0;
        capacity = 0;
        currentFloor = 0;
        maxFloor = 0;
        isWorking = false;
        company = null;

        boolean isValid = true;

        if (bName != null && !bName.isEmpty()) {
            buildingName = bName;
        } else {
            System.out.println("Invalid Building Name");
            isValid = false;
        }

        if (eNumber > 0) {
            elevatorNumber = eNumber;
        } else {
            System.out.println("Invalid Elevator Number");
            isValid = false;
        }

        if (cap > 0) {
            capacity = cap;
        } else {
            System.out.println("Invalid Capacity");
            isValid = false;
        }

        if (maxFlr > 0) {
            maxFloor = maxFlr;
        } else {
            System.out.println("Invalid Max Floor");
            isValid = false;
        }

        if (currFloor >= 0 && currFloor <= maxFlr) {
            currentFloor = currFloor;
        } else {
            System.out.println("Invalid Current Floor");
            isValid = false;
        }

        isWorking = working;

        if (comp != null && !comp.isEmpty()) {
            company = comp;
        } else {
            System.out.println("Invalid Company Name");
            isValid = false;
        }

        return isValid;
    }

    
    public static boolean createElevator(String bName, int eNumber,
                                         int cap, int currFloor,
                                         int maxFlr, boolean working,
                                         String comp) {

        boolean result = validateElevator(bName, eNumber, cap,
                                          currFloor, maxFlr,
                                          working, comp);

        if (result) {
            System.out.println("Elevator Created Successfully ");
        } else {
            System.out.println("Elevator Creation Failed ");
        }

        return result;
    }

 
    public static void getElevatorDetails() {

        System.out.println("------ Elevator Details ------");
        System.out.println("Building Name: " + buildingName);
        System.out.println("Elevator Number: " + elevatorNumber);
        System.out.println("Capacity: " + capacity + " persons");
        System.out.println("Current Floor: " + currentFloor);
        System.out.println("Max Floor: " + maxFloor);
        System.out.println("Working Status: " + isWorking);
        System.out.println("Company: " + company);
        System.out.println("--------------------------------\n");
    }
}