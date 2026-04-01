class TelevisionExecutor {

    public static void main(String[] args){

        Television tv = new Television();

        tv.addChannel("Nick");
        tv.addChannel("Animal Planet");
        tv.addChannel("Star Plus");
        tv.addChannel("Zee TV");
        tv.addChannel("Colors kannada");
        tv.addChannel("udaya tv");
        tv.addChannel("Chintu Tv");
        tv.addChannel("Sony Sports");
        tv.addChannel("Discovery");
        tv.addChannel("National Geographic");
        tv.addChannel("VH1");
        tv.addChannel("Cartoon Network");
        tv.addChannel("Pogo");
        tv.addChannel("ABP News");
        tv.addChannel("History TV18");
        tv.addChannel("MTV");
        tv.addChannel("DD National");

        System.out.println("TV Channel List:");
        tv.getChannels();

        int i = 5;
        String name = tv.getChannelByIndex(i);
        System.out.println("the channel at index " + i + " is " + name);

        String channel = "Discovery";
        int index = tv.getIndexByChannel(channel);
        System.out.println("the index at " + channel + " is " + index);

      
        boolean updated = tv.updateChannel("Discovery", "Discovery HD");
        System.out.println("Channel updated: " + updated);

     
        boolean deleted = tv.deleteChannel("Nick");
        System.out.println("Channel deleted: " + deleted);

       
        System.out.println("Final Channel List:");
        tv.getChannels();
		
		Television tv1 = new Television();

        String channels[] = {
            "StarPlus", "ZeeTV", "SonyTV", "Colors",
            "SunTV", "UdayaTV", "ETV", "Asianet",
            "StarSports", "SonySports", "Discovery",
            "NationalGeographic", "HistoryTV18",
            "CartoonNetwork", "Pogo", "Nick", "DDNational"
        };

        tv1.createChannelNames(channels, 17);
        tv1.getChannelNames();
    }
}