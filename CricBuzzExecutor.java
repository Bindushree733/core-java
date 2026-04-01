class CricBuzzExecutor {

    public static void main(String[] args){

        CricBuzz cricbuzz = new CricBuzz();

        cricbuzz.addTeam("India");
        cricbuzz.addTeam("Bangladesh");
        cricbuzz.addTeam("South Africa");
        cricbuzz.addTeam("Sri Lanka");
        cricbuzz.addTeam("New Zealand");
        cricbuzz.addTeam("Australia");
        cricbuzz.addTeam("England");
        cricbuzz.addTeam("Pakistan");

        System.out.println("Cricket Teams List:");
        cricbuzz.getTeams();

        int i = 3;
        String name = cricbuzz.getTeamByIndex(3);
        System.out.println("the team at index " + i + " is " + name);

        String team = "India";
        int index = cricbuzz.getIndexByTeam(team);
        System.out.println("the index at " + team + " is " + index);
		
		CricBuzz cricBuzz1 = new CricBuzz();

        String teams[] = {
            "India", "Australia", "England", "Pakistan",
            "South Africa", "New Zealand", "Sri Lanka", "Bangladesh"
        };

        cricBuzz1.createTeamNames(teams, 8);
        cricBuzz1.getTeamNames();
    }
}