class Element {

    int elementId;
    String elementName;
    String symbol;
    int atomicNumber;
    double atomicWeight;
    String state;
    String group;
    boolean metal;

    Element(int elementId, String elementName, String symbol,
            int atomicNumber, double atomicWeight,
            String state, String group, boolean metal) {

        this.elementId = elementId;
        this.elementName = elementName;
        this.symbol = symbol;
        this.atomicNumber = atomicNumber;
        this.atomicWeight = atomicWeight;
        this.state = state;
        this.group = group;
        this.metal = metal;
    }

    public void getElementDetails() {

        System.out.println("Element Id: " + elementId);
        System.out.println("Element Name: " + elementName);
        System.out.println("Symbol: " + symbol);
        System.out.println("Atomic Number: " + atomicNumber);
        System.out.println("Atomic Weight: " + atomicWeight);
        System.out.println("State: " + state);
        System.out.println("Group: " + group);
        System.out.println("Metal: " + metal);
    }
}