class Machine {

    int machineId;
    String machineName;
    String machineType;
    String manufacturer;
    String powerSource;
    double cost;
    String capacity;
    String status;

    Machine(int machineId, String machineName, String machineType,
            String manufacturer, String powerSource, double cost,
            String capacity, String status) {

        this.machineId = machineId;
        this.machineName = machineName;
        this.machineType = machineType;
        this.manufacturer = manufacturer;
        this.powerSource = powerSource;
        this.cost = cost;
        this.capacity = capacity;
        this.status = status;
    }

    public void getMachineDetails() {

        System.out.println("Machine Id: " + machineId);
        System.out.println("Machine Name: " + machineName);
        System.out.println("Machine Type: " + machineType);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Power Source: " + powerSource);
        System.out.println("Cost: " + cost);
        System.out.println("Capacity: " + capacity);
        System.out.println("Status: " + status);
    }
}