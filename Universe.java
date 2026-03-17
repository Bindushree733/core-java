class Universe {

    int universeId;
    String universeName;
    String galaxy;
    double ageInBillionYears;
    String discoveredBy;
    long totalStars;
    String theory;
    int rating;

    Earth earth;

    Universe(int universeId, String universeName, String galaxy,
             double ageInBillionYears, String discoveredBy,
             long totalStars, String theory,
             int rating, Earth earth) {

        this.universeId = universeId;
        this.universeName = universeName;
        this.galaxy = galaxy;
        this.ageInBillionYears = ageInBillionYears;
        this.discoveredBy = discoveredBy;
        this.totalStars = totalStars;
        this.theory = theory;
        this.rating = rating;
        this.earth = earth;
    }

    public void getEarthDetails() {

        System.out.println("Universe Id: " + universeId);
        System.out.println("Universe Name: " + universeName);
        System.out.println("Galaxy: " + galaxy);
        System.out.println("Age In Billion Years: " + ageInBillionYears);
        System.out.println("Discovered By: " + discoveredBy);
        System.out.println("Total Stars: " + totalStars);
        System.out.println("Theory: " + theory);
        System.out.println("Rating: " + rating);

        earth.getEarthDetails();

        System.out.println("------------------------------------");
    }
}