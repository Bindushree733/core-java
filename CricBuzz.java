class CricBuzz {

    public String teamNames[] = new String[8];
    int index;

    public boolean addTeam(String team){
        boolean isTeamAdded = false;

        if(index < teamNames.length){
            if(team != null){
                teamNames[index++] = team;
                isTeamAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isTeamAdded;
    }

    public void getTeams(){
        for(String t : teamNames){
            System.out.println(t);
        }
    }

    public String getTeamByIndex(int index){
        String t = null;

        if(index < teamNames.length){
            t = teamNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return t;
    }

    public int getIndexByTeam(String team){
        int i = 0;

        for(String t : teamNames){
            System.out.println(t);
            if(team == t){
                return i;
            }
            i++;
        }

        return i;
    }
	
	public boolean createTeamNames(String teamNames[], int size) {
        boolean isTeamNamesCreated = false;

        if (size == this.teamNames.length) {
            this.teamNames = teamNames;
            isTeamNamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isTeamNamesCreated;
    }

    public void getTeamNames() {
        for (String name : teamNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}