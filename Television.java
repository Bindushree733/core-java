class Television {
    String channelNames[] = new String[17];
    int index;

    public boolean addChannel(String channel){
        boolean isAdded = false;

        if(channel != null && !channel.isEmpty()){
            if(index < channelNames.length){
                channelNames[index] = channel;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid channel name");
        }

        return isAdded;
    }

    public void getChannels(){
        for(String ch : channelNames){
            System.out.println(ch);
        }
    }
}