class Casino {

    int casinoId;
    String casinoName;
    String gameType;
    int machines;
    String manager;
    String country;
    double jackpot;
    int staff;

    Casino(int casinoId, String casinoName, String gameType,
           int machines, String manager, String country,
           double jackpot, int staff) {

        this.casinoId = casinoId;
        this.casinoName = casinoName;
        this.gameType = gameType;
        this.machines = machines;
        this.manager = manager;
        this.country = country;
        this.jackpot = jackpot;
        this.staff = staff;
    }

    public void getCasinoDetails() {

        System.out.println("Casino Id: " + casinoId);
        System.out.println("Casino Name: " + casinoName);
        System.out.println("Game Type: " + gameType);
        System.out.println("Machines: " + machines);
        System.out.println("Manager: " + manager);
        System.out.println("Country: " + country);
        System.out.println("Jackpot: " + jackpot);
        System.out.println("Staff: " + staff);
    }
}