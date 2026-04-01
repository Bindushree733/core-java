class Television {

    public String channelNames[] = new String[17];
    int index;

    public boolean addChannel(String channel){
        boolean isChannelAdded = false;

        if(index < channelNames.length){
            if(channel != null){
                channelNames[index++] = channel;
                isChannelAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isChannelAdded;
    }

    public void getChannels(){
        for(String ch : channelNames){
            System.out.println(ch);
        }
    }

    public String getChannelByIndex(int index){
        String ch = null;

        if(index < channelNames.length){
            ch = channelNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return ch;
    }

    public int getIndexByChannel(String channel){
        int i = 0;

        for(String ch : channelNames){
            System.out.println(ch);
            if(channel == ch){
                return i;
            }
            i++;
        }

        return i;
    }

  
    public boolean updateChannel(String existingChannel, String updatedChannel){
        boolean isUpdated = false;

        if(updatedChannel != null){
            for(int i = 0; i < channelNames.length; i++){
                if(channelNames[i] == existingChannel){
                    channelNames[i] = updatedChannel;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("channel not found " + existingChannel);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

  
    public boolean deleteChannel(String channel){
        boolean isDeleted = false;

        if(channel != null){
            for(int i = 0; i < channelNames.length; i++){

                if(channelNames[i] == channel){

                    for(int j = i; j < channelNames.length - 1; j++){
                        channelNames[j] = channelNames[j + 1];
                    }

                    channelNames[channelNames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("channel not found " + channel);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	 public boolean createChannelNames(String channelNames[], int size) {
        boolean isChannelNamesCreated = false;

        if (size == this.channelNames.length) {
            this.channelNames = channelNames;
            isChannelNamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isChannelNamesCreated;
    }

    public void getChannelNames() {
        for (String name : channelNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
}