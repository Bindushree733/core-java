class Factory {

    int factoryId;
    String factoryName;
    String location;
    int workers;
    String owner;
    String productType;
    double revenue;
    int rating;

    Machine machine;

    Factory(int factoryId, String factoryName, String location,
            int workers, String owner, String productType,
            double revenue, int rating, Machine machine) {

        this.factoryId = factoryId;
        this.factoryName = factoryName;
        this.location = location;
        this.workers = workers;
        this.owner = owner;
        this.productType = productType;
        this.revenue = revenue;
        this.rating = rating;
        this.machine = machine;
    }

    public void getMachineDetails() {

        System.out.println("Factory Id: " + factoryId);
        System.out.println("Factory Name: " + factoryName);
        System.out.println("Location: " + location);
        System.out.println("Workers: " + workers);
        System.out.println("Owner: " + owner);
        System.out.println("Product Type: " + productType);
        System.out.println("Revenue: " + revenue);
        System.out.println("Rating: " + rating);

        machine.getMachineDetails();

        System.out.println("------------------------------------");
    }
}