class Franchise {

    int franchiseId;
    String franchiseName;
    String teamOwner;
    String country;
    int drivers;
    double teamBudget;

    Franchise(int franchiseId, String franchiseName, String teamOwner,
              String country, int drivers, double teamBudget) {

        this.franchiseId = franchiseId;
        this.franchiseName = franchiseName;
        this.teamOwner = teamOwner;
        this.country = country;
        this.drivers = drivers;
        this.teamBudget = teamBudget;
    }

    public void getFranchiseDetails() {

        System.out.println("The franchise id is " + franchiseId);
        System.out.println("The franchise name is " + franchiseName);
        System.out.println("The team owner is " + teamOwner);
        System.out.println("The country is " + country);
        System.out.println("The number of drivers is " + drivers);
        System.out.println("The team budget is " + teamBudget);
    }
}