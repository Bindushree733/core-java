class Movie {

   
    static String title;
    static String director;
    static String language;
    static double budget;
    static double rating;
    static int duration;   
    static boolean is3D;

   
    public static boolean validateMovie(String t, String d, String lang,double b, double r, int dur,boolean threeD) {

        
        title = null;
        director = null;
        language = null;
        budget = 0;
        rating = 0;
        duration = 0;
        is3D = false;

        boolean isValid = true;

        if (t != null && !t.isEmpty()) {
            title = t;
        } else {
            System.out.println("Invalid Title");
            isValid = false;
        }

        if (d != null && !d.isEmpty()) {
            director = d;
        } else {
            System.out.println("Invalid Director");
            isValid = false;
        }

        if (lang != null && !lang.isEmpty()) {
            language = lang;
        } else {
            System.out.println("Invalid Language");
            isValid = false;
        }

        if (b > 0) {
            budget = b;
        } else {
            System.out.println("Invalid Budget");
            isValid = false;
        }

        if (r >= 0 && r <= 5) {
            rating = r;
        } else {
            System.out.println("Invalid Rating");
            isValid = false;
        }

        if (dur > 0) {
            duration = dur;
        } else {
            System.out.println("Invalid Duration");
            isValid = false;
        }

        is3D = threeD;

        return isValid;
    }


    public static boolean createMovie(String t, String d, String lang,
                                      double b, double r, int dur,
                                      boolean threeD) {

        boolean result = validateMovie(t, d, lang, b, r, dur, threeD);

        if (result) {
            System.out.println("Movie Created Successfully");
        } else {
            System.out.println("Movie Creation Failed");
        }

        return result;
    }

   
    public static void getMovieDetails() {

        System.out.println("------ Movie Details ------");
        System.out.println("Title: " + title);
        System.out.println("Director: " + director);
        System.out.println("Language: " + language);
        System.out.println("Budget: ₹" + budget + " Crores");
        System.out.println("Rating: " + rating);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("3D Movie: " + is3D);
        System.out.println("----------------------------\n");
    }
}