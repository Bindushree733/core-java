class Formula1 {

    int raceId;
    String raceName;
    String location;
    int laps;
    String sponsor;
    double prizeMoney;

    Franchise franchise;

    Formula1(int raceId, String raceName, String location,
             int laps, String sponsor, double prizeMoney, Franchise franchise) {

        this.raceId = raceId;
        this.raceName = raceName;
        this.location = location;
        this.laps = laps;
        this.sponsor = sponsor;
        this.prizeMoney = prizeMoney;
        this.franchise = franchise;
    }

    public void getFranchiseDetails() {

        System.out.println("The race id is " + raceId);
        System.out.println("The race name is " + raceName);
        System.out.println("The race location is " + location);
        System.out.println("The race laps are " + laps);
        System.out.println("The race sponsor is " + sponsor);
        System.out.println("The prize money is " + prizeMoney);

        franchise.getFranchiseDetails();

        System.out.println("------------------------------------");
    }
}