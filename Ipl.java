class Ipl {

    int iplId;
    String teamName;
    String homeGround;
    int trophies;
    String captain;
    String coach;
    double teamValue;
    int ranking;

    Player player;

    Ipl(int iplId, String teamName, String homeGround,
        int trophies, String captain, String coach,
        double teamValue, int ranking, Player player) {

        this.iplId = iplId;
        this.teamName = teamName;
        this.homeGround = homeGround;
        this.trophies = trophies;
        this.captain = captain;
        this.coach = coach;
        this.teamValue = teamValue;
        this.ranking = ranking;
        this.player = player;
    }

    public void getPlayerDetails() {

        System.out.println("IPL Id: " + iplId);
        System.out.println("Team Name: " + teamName);
        System.out.println("Home Ground: " + homeGround);
        System.out.println("Trophies: " + trophies);
        System.out.println("Captain: " + captain);
        System.out.println("Coach: " + coach);
        System.out.println("Team Value: " + teamValue);
        System.out.println("Ranking: " + ranking);

        player.getPlayerDetails();

        System.out.println("------------------------------------");
    }
}