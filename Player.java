class Player {

    int playerId;
    String playerName;
    String role;
    String nationality;
    int jerseyNumber;
    int matches;
    int runs;
    double strikeRate;

    Player(int playerId, String playerName, String role,
           String nationality, int jerseyNumber, int matches,
           int runs, double strikeRate) {

        this.playerId = playerId;
        this.playerName = playerName;
        this.role = role;
        this.nationality = nationality;
        this.jerseyNumber = jerseyNumber;
        this.matches = matches;
        this.runs = runs;
        this.strikeRate = strikeRate;
    }

    public void getPlayerDetails() {

        System.out.println("Player Id: " + playerId);
        System.out.println("Player Name: " + playerName);
        System.out.println("Role: " + role);
        System.out.println("Nationality: " + nationality);
        System.out.println("Jersey Number: " + jerseyNumber);
        System.out.println("Matches: " + matches);
        System.out.println("Runs: " + runs);
        System.out.println("Strike Rate: " + strikeRate);
    }
}