class PsFive {

    static String consoleName = "Sony PlayStation 5";
    static String company = "Sony";
    static double storage = 825;
    static boolean supports4K = true;

    
    static class Playstore {

        static String gameName;
        static String developer;
        static double gameSize;
        static double rating;
        static boolean isOnline;
        static String genre;
        static double price;
        static String version;
        static int downloads;

       
        public static boolean validateApp(String gName, String dev,double size, double rate,boolean online, String gen,
		double pr, String ver, int down) {

            
            gameName = null;
            developer = null;
            gameSize = 0;
            rating = 0;
            isOnline = false;
            genre = null;
            price = 0;
            version = null;
            downloads = 0;

            boolean isValid = true;

            if (gName != null && !gName.isEmpty()) {
                gameName = gName;
            } else {
                System.out.println("Invalid Game Name");
                isValid = false;
            }

            if (dev != null && !dev.isEmpty()) {
                developer = dev;
            } else {
                System.out.println("Invalid Developer");
                isValid = false;
            }

            if (size > 0) {
                gameSize = size;
            } else {
                System.out.println("Invalid Game Size");
                isValid = false;
            }

            if (rate >= 0 && rate <= 5) {
                rating = rate;
            } else {
                System.out.println("Invalid Rating");
                isValid = false;
            }

            isOnline = online;

            if (gen != null && !gen.isEmpty()) {
                genre = gen;
            } else {
                System.out.println("Invalid Genre");
                isValid = false;
            }

            if (pr >= 0) {
                price = pr;
            } else {
                System.out.println("Invalid Price");
                isValid = false;
            }

            if (ver != null && !ver.isEmpty()) {
                version = ver;
            } else {
                System.out.println("Invalid Version");
                isValid = false;
            }

            if (down >= 0) {
                downloads = down;
            } else {
                System.out.println("Invalid Downloads");
                isValid = false;
            }

            return isValid;
        }

       
        public static boolean createApp(String gName, String dev,
                                        double size, double rate,
                                        boolean online, String gen,
                                        double pr, String ver, int down) {

            boolean result = validateApp(gName, dev, size, rate,
                                         online, gen, pr, ver, down);

            if (result) {
                System.out.println("Game added to PS5 Playstore ");
            } else {
                System.out.println("Game addition failed ");
            }

            return result;
        }

        
        public static void getAppDetails() {

            System.out.println("===== PS5 Playstore Game Details =====");
            System.out.println("Console: " + consoleName);
            System.out.println("Company: " + company);
            System.out.println("Storage: " + storage + " GB");
            System.out.println("Supports 4K: " + supports4K);

            System.out.println("Game Name: " + gameName);
            System.out.println("Developer: " + developer);
            System.out.println("Game Size: " + gameSize + " GB");
            System.out.println("Rating: " + rating);
            System.out.println("Online Supported: " + isOnline);
            System.out.println("Genre: " + genre);
            System.out.println("Price: ₹" + price);
            System.out.println("Version: " + version);
            System.out.println("Downloads: " + downloads);
            System.out.println("=======================================\n");
        }
    }
}