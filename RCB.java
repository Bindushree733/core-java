class RCB {

    public String playerNames[] = new String[15];
    int index;

    public boolean addPlayer(String player){
        boolean isPlayerAdded = false;

        if(index < playerNames.length){
            if(player != null){
                playerNames[index++] = player;
                isPlayerAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isPlayerAdded;
    }

    public void getPlayers(){
        for(String p : playerNames){
            System.out.println(p);
        }
    }

    public String getPlayerByIndex(int index){
        String p = null;

        if(index < playerNames.length){
            p = playerNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return p;
    }

    public int getIndexByPlayer(String player){
        int i = 0;

        for(String p : playerNames){
            System.out.println(p);
            if(player == p){
                return i;
            }
            i++;
        }

        return i;
    }

   
    public boolean updatePlayer(String existingPlayer, String updatedPlayer){
        boolean isUpdated = false;

        if(updatedPlayer != null){
            for(int i = 0; i < playerNames.length; i++){
                if(playerNames[i] == existingPlayer){
                    playerNames[i] = updatedPlayer;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("player not found " + existingPlayer);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

  
    public boolean deletePlayer(String player){
        boolean isDeleted = false;

        if(player != null){
            for(int i = 0; i < playerNames.length; i++){

                if(playerNames[i] == player){

                    for(int j = i; j < playerNames.length - 1; j++){
                        playerNames[j] = playerNames[j + 1];
                    }

                    playerNames[playerNames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("player not found " + player);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	
	public boolean createPlayerNames(String playerNames[], int size) {
        boolean isPlayerNamesCreated = false;

        if (size == this.playerNames.length) {
            this.playerNames = playerNames;
            isPlayerNamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isPlayerNamesCreated;
    }

    public void getPlayerNames() {
        for (String name : playerNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}