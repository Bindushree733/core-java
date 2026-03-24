class Wonderla {
    String waterGames[] = new String[22];
    int index;

    public boolean addWaterGame(String game){
        boolean isAdded = false;

        if(game != null && !game.isEmpty()){
            if(index < waterGames.length){
                waterGames[index] = game;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid water game");
        }

        return isAdded;
    }

    public void getWaterGames(){
        for(String g : waterGames){
            System.out.println(g);
        }
    }
}