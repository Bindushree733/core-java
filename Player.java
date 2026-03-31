class Player {

    private int playerId;
    private String playerName;
    private String country;
    private String role;
    private int matches;
    private int runs;
    private int wickets;

  
    public void setPlayerId(int playerId){ 
	this.playerId = playerId; 
	}
    public void setPlayerName(String playerName){
	this.playerName = playerName;
	}
    public void setCountry(String country){
	this.country = country;
	}
    public void setRole(String role){
	this.role = role; 
	}
    public void setMatches(int matches){
	this.matches = matches; 
	}
    public void setRuns(int runs){
	this.runs = runs; 
	}
    public void setWickets(int wickets){
	this.wickets = wickets; 
	}

  
    public int getPlayerId(){
	return playerId; 
	}
    public String getPlayerName(){ 
	return playerName; 
	}
    public String getCountry(){ 
	return country;
	}
    public String getRole(){
	return role;
	}
    public int getMatches(){
	return matches; 
	}
    public int getRuns(){
	return runs; 
	}
    public int getWickets(){
	return wickets;
	}
}