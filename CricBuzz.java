class CricBuzz {
    String teamNames[] = new String[8];
    int index;

    public boolean addTeam(String team){
        boolean isAdded = false;

        if(team != null && !team.isEmpty()){
            if(index < teamNames.length){
                teamNames[index] = team;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid team name");
        }

        return isAdded;
    }

    public void getTeams(){
        for(String t : teamNames){
            System.out.println(t);
        }
    }
}