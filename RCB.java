class RCB {
    String playerNames[] = new String[15];
    int index;

    public boolean addPlayer(String player){
        boolean isAdded = false;

        if(player != null && !player.isEmpty()){
            if(index < playerNames.length){
                playerNames[index] = player;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid player name");
        }

        return isAdded;
    }

    public void getPlayers(){
        for(String p : playerNames){
            System.out.println(p);
        }
    }
}