class Package {

    int packageId;
    String packageName;
    String destination;
    int durationDays;
    double price;
    String transport;
    String hotelType;
    boolean guideIncluded;

    Package(int packageId, String packageName, String destination,
            int durationDays, double price, String transport,
            String hotelType, boolean guideIncluded) {

        this.packageId = packageId;
        this.packageName = packageName;
        this.destination = destination;
        this.durationDays = durationDays;
        this.price = price;
        this.transport = transport;
        this.hotelType = hotelType;
        this.guideIncluded = guideIncluded;
    }

    public void getPackageDetails() {

        System.out.println("Package Id: " + packageId);
        System.out.println("Package Name: " + packageName);
        System.out.println("Destination: " + destination);
        System.out.println("Duration Days: " + durationDays);
        System.out.println("Price: " + price);
        System.out.println("Transport: " + transport);
        System.out.println("Hotel Type: " + hotelType);
        System.out.println("Guide Included: " + guideIncluded);
    }
}