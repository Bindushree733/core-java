class Wonderla {

    public String waterGames[] = new String[22];
    int index;

    public boolean addWaterGame(String game){
        boolean isWaterGameAdded = false;

        if(index < waterGames.length){
            if(game != null){
                waterGames[index++] = game;
                isWaterGameAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isWaterGameAdded;
    }

    public void getWaterGames(){
        for(String g : waterGames){
            System.out.println(g);
        }
    }

    public String getWaterGameByIndex(int index){
        String g = null;

        if(index < waterGames.length){
            g = waterGames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return g;
    }

    public int getIndexByWaterGame(String game){
        int i = 0;

        for(String g : waterGames){
            System.out.println(g);
            if(game == g){
                return i;
            }
            i++;
        }

        return i;
    }

   
    public boolean updateWaterGame(String existingGame, String updatedGame){
        boolean isUpdated = false;

        if(updatedGame != null){
            for(int i = 0; i < waterGames.length; i++){
                if(waterGames[i] == existingGame){
                    waterGames[i] = updatedGame;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("water game not found " + existingGame);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

  
    public boolean deleteWaterGame(String game){
        boolean isDeleted = false;

        if(game != null){
            for(int i = 0; i < waterGames.length; i++){

                if(waterGames[i] == game){

                    for(int j = i; j < waterGames.length - 1; j++){
                        waterGames[j] = waterGames[j + 1];
                    }

                    waterGames[waterGames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("water game not found " + game);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	public boolean createWaterGames(String waterGames[], int size) {
        boolean isWaterGamesCreated = false;

        if (size == this.waterGames.length) {
            this.waterGames = waterGames;
            isWaterGamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isWaterGamesCreated;
    }

    public void getWaterGamesNames() {
        for (String name : waterGames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}