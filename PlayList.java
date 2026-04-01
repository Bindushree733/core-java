class PlayList {

    public String songNames[] = new String[15];
    int index;

    public boolean addSong(String song){
        boolean isSongAdded = false;

        if(index < songNames.length){
            if(song != null){
                songNames[index++] = song;
                isSongAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isSongAdded;
    }

    public void getSongs(){
        for(String s : songNames){
            System.out.println(s);
        }
    }

    public String getSongByIndex(int index){
        String s = null;

        if(index < songNames.length){
            s = songNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return s;
    }

    public int getIndexBySong(String song){
        int i = 0;

        for(String s : songNames){
            System.out.println(s);
            if(song == s){
                return i;
            }
            i++;
        }

        return i;
    }

 
    public boolean updateSong(String existingSong, String updatedSong){
        boolean isUpdated = false;

        if(updatedSong != null){
            for(int i = 0; i < songNames.length; i++){
                if(songNames[i] == existingSong){
                    songNames[i] = updatedSong;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("song not found " + existingSong);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

   
    public boolean deleteSong(String song){
        boolean isDeleted = false;

        if(song != null){
            for(int i = 0; i < songNames.length; i++){

                if(songNames[i] == song){

                    for(int j = i; j < songNames.length - 1; j++){
                        songNames[j] = songNames[j + 1];
                    }

                    songNames[songNames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("song not found " + song);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	public boolean createSongNames(String songNames[], int size) {
        boolean isSongNamesCreated = false;

        if (size == this.songNames.length) {
            this.songNames = songNames;
            isSongNamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isSongNamesCreated;
    }

    public void getSongNames() {
        for (String name : songNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}