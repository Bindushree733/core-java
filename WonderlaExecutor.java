class WonderlaExecutor {

    public static void main(String[] args){

        Wonderla wonderla = new Wonderla();

        wonderla.addWaterGame("Water Pendulum");
        wonderla.addWaterGame("Water Slides");
        wonderla.addWaterGame("Wave Pool");
        wonderla.addWaterGame("Lazy River");
        wonderla.addWaterGame("Rain Disco");
        wonderla.addWaterGame("Boomerang");
        wonderla.addWaterGame("Harakiri");
        wonderla.addWaterGame("Jungle Lagoon");
        wonderla.addWaterGame("Play Pool");
        wonderla.addWaterGame("Twister Ride");
        wonderla.addWaterGame("Fun Racers");
        wonderla.addWaterGame("Splash");
        wonderla.addWaterGame("Kids Pool");
        wonderla.addWaterGame("Rapid River");
        wonderla.addWaterGame("Drop Loop");
        wonderla.addWaterGame("Aqua Loop");
        wonderla.addWaterGame("Super Splash");
        wonderla.addWaterGame("Wave Rider");
        wonderla.addWaterGame("Multi Lane Slide");
        wonderla.addWaterGame("Water Coaster");
        wonderla.addWaterGame("Family Slide");

        System.out.println("Wonderla Water Games:");
        wonderla.getWaterGames();

        int i = 5;
        String name = wonderla.getWaterGameByIndex(i);
        System.out.println("the water game at index " + i + " is " + name);

        String game = "Wave Pool";
        int index = wonderla.getIndexByWaterGame(game);
        System.out.println("the index at " + game + " is " + index);

      
        boolean updated = wonderla.updateWaterGame("Wave Pool", "Mega Wave Pool");
        System.out.println("Water game updated: " + updated);

      
        boolean deleted = wonderla.deleteWaterGame("Rain Disco");
        System.out.println("Water game deleted: " + deleted);

   
        System.out.println("Final Water Games List:");
        wonderla.getWaterGames();
		
		Wonderla wonderla1 = new Wonderla();

        String games[] = {
            "WavePool", "LazyRiver", "RainDisco", "WaterPendulum",
            "Boomerang", "Harakiri", "Twisters", "PlayPool",
            "KidsPlay", "AquaDance", "DropLoop", "JungleLagoon",
            "WaterSlides", "RapidRiver", "FamilyPool",
            "FunRacers", "WaveRider", "WaterCoaster",
            "SplashPad", "AquaTunnel", "MiniSlides", "FloatRide"
        };

        wonderla1.createWaterGames(games, 22);
        wonderla1.getWaterGamesNames();
    }
}