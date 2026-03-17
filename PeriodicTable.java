class PeriodicTable {

    int tableId;
    String tableName;
    String scientist;
    int totalElements;
    String discoveredYear;
    String category;
    double atomicScale;
    int version;

    Element element;

    PeriodicTable(int tableId, String tableName, String scientist,
                  int totalElements, String discoveredYear,
                  String category, double atomicScale,
                  int version, Element element) {

        this.tableId = tableId;
        this.tableName = tableName;
        this.scientist = scientist;
        this.totalElements = totalElements;
        this.discoveredYear = discoveredYear;
        this.category = category;
        this.atomicScale = atomicScale;
        this.version = version;
        this.element = element;
    }

    public void getElementDetails() {

        System.out.println("Table Id: " + tableId);
        System.out.println("Table Name: " + tableName);
        System.out.println("Scientist: " + scientist);
        System.out.println("Total Elements: " + totalElements);
        System.out.println("Discovered Year: " + discoveredYear);
        System.out.println("Category: " + category);
        System.out.println("Atomic Scale: " + atomicScale);
        System.out.println("Version: " + version);

        element.getElementDetails();

        System.out.println("------------------------------------");
    }
}