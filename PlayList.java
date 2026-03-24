class PlayList {
    String songNames[] = new String[15];
    int index;

    public boolean addSong(String song){
        boolean isAdded = false;

        if(song != null && !song.isEmpty()){
            if(index < songNames.length){
                songNames[index] = song;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid song name");
        }

        return isAdded;
    }

    public void getSongs(){
        for(String s : songNames){
            System.out.println(s);
        }
    }
}