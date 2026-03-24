class CricBuzzExecutor {
    public static void main(String[] args){

        CricBuzz cricbuzz = new CricBuzz();

        cricbuzz.addTeam("India");
        cricbuzz.addTeam("Australia");
        cricbuzz.addTeam("England");
        cricbuzz.addTeam("Pakistan");
        cricbuzz.addTeam("South Africa");
        cricbuzz.addTeam("New Zealand");
        cricbuzz.addTeam("Sri Lanka");
        cricbuzz.addTeam("Bangladesh");

        System.out.println("Cricket Teams List:");
        cricbuzz.getTeams();
    }
}