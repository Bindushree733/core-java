class FactoryExecutor {

    public static void main(String[] args) {

        Factory f1 = new Factory(1, "Tata Motors Plant", "Pune", 500, "Tata Group", "Automobiles", 8000000, 5,
                new Machine(101, "Assembly Robot", "Automation", "ABB", "Electric", 500000, "High", "Active"));

        Factory f2 = new Factory(2, "Toyota Plant", "Bangalore", 450, "Toyota", "Cars", 7500000, 5,
                new Machine(102, "Paint Robot", "Automation", "KUKA", "Electric", 400000, "Medium", "Active"));

        Factory f3 = new Factory(3, "Samsung Electronics", "Noida", 600, "Samsung", "Electronics", 9000000, 5,
                new Machine(103, "Chip Machine", "Semiconductor", "ASML", "Electric", 800000, "High", "Active"));

        Factory f4 = new Factory(4, "Nestle Factory", "Goa", 300, "Nestle", "Food", 4000000, 4,
                new Machine(104, "Packaging Machine", "Automatic", "Bosch", "Electric", 250000, "Medium", "Active"));

        Factory f5 = new Factory(5, "Amul Dairy", "Gujarat", 350, "Amul", "Dairy", 5000000, 5,
                new Machine(105, "Milk Processing Machine", "Food Processing", "Tetra Pak", "Electric", 300000, "High", "Active"));

        f1.getMachineDetails();
        f2.getMachineDetails();
        f3.getMachineDetails();
        f4.getMachineDetails();
        f5.getMachineDetails();
    }
}