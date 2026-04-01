class NetflixExecutor {

    public static void main(String[] args){

        Netflix netflix = new Netflix();

        netflix.addWebSeries("The Witcher");
        netflix.addWebSeries("Stranger Things");
        netflix.addWebSeries("Goblin");
        netflix.addWebSeries("Boys over flowers");
        netflix.addWebSeries("hiers");
        netflix.addWebSeries("lovely runner");
        netflix.addWebSeries("Friends");
        netflix.addWebSeries("falling into your smile");
        netflix.addWebSeries("Extrodinary you");
        netflix.addWebSeries("Sherlock");
        netflix.addWebSeries("put your head on my sholder");
        netflix.addWebSeries("Money Heist");
        netflix.addWebSeries("our beloyed summer");
        netflix.addWebSeries("The Crown");
        netflix.addWebSeries("Ozark");
        netflix.addWebSeries("You");
        netflix.addWebSeries("Squid Game");
        netflix.addWebSeries("Black Mirror");

        System.out.println("Web Series List:");
        netflix.getWebSeries();

        int i = 5;
        String name = netflix.getWebSeriesByIndex(i);
        System.out.println("the web series at index " + i + " is " + name);

        String series = "Black Mirror";
        int index = netflix.getIndexByWebSeries(series);
        System.out.println("the index at " + series + " is " + index);

      
        boolean updated = netflix.updateWebSeries("Black Mirror", "Black Mirror Updated");
        System.out.println("Web series updated: " + updated);

     
        boolean deleted = netflix.deleteWebSeries("Goblin");
        System.out.println("Web series deleted: " + deleted);

   
        System.out.println("Final Web Series List:");
        netflix.getWebSeries();
		
		Netflix netflix1 = new Netflix();

        String seriesNames[] = {
            "StrangerThings", "MoneyHeist", "Dark", "TheWitcher",
            "BreakingBad", "Narcos", "Wednesday", "Ozark",
            "Lucifer", "TheCrown", "BlackMirror", "SquidGame",
            "You", "PeakyBlinders", "SexEducation", "Elite",
            "Vikings", "SacredGames"
        };

        netflix1.createWebSeries(seriesNames, 18);
        netflix1.getWebSeriesNames();
    }
}