class PeriodicTableExecutor {

    public static void main(String[] args) {

        PeriodicTable t1 = new PeriodicTable(1, "Modern Table", "Mendeleev", 118, "1869", "Chemistry", 1.0, 1,
                new Element(101, "Hydrogen", "H", 1, 1.008, "Gas", "Non Metal", false));

        PeriodicTable t2 = new PeriodicTable(2, "Modern Table", "Mendeleev", 118, "1869", "Chemistry", 1.0, 1,
                new Element(102, "Helium", "He", 2, 4.0026, "Gas", "Noble Gas", false));

        PeriodicTable t3 = new PeriodicTable(3, "Modern Table", "Mendeleev", 118, "1869", "Chemistry", 1.0, 1,
                new Element(103, "Lithium", "Li", 3, 6.94, "Solid", "Alkali Metal", true));

        PeriodicTable t4 = new PeriodicTable(4, "Modern Table", "Mendeleev", 118, "1869", "Chemistry", 1.0, 1,
                new Element(104, "Carbon", "C", 6, 12.011, "Solid", "Non Metal", false));

        PeriodicTable t5 = new PeriodicTable(5, "Modern Table", "Mendeleev", 118, "1869", "Chemistry", 1.0, 1,
                new Element(105, "Oxygen", "O", 8, 15.999, "Gas", "Non Metal", false));

        t1.getElementDetails();
        t2.getElementDetails();
        t3.getElementDetails();
        t4.getElementDetails();
        t5.getElementDetails();
    }
}