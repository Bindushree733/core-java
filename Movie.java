class Movie {

    int movieId;
    String movieName;
    String genre;
    String director;
    int releaseYear;
    double budget;
    String hero;
    boolean hit;

    Movie(int movieId, String movieName, String genre,
          String director, int releaseYear,
          double budget, String hero, boolean hit) {

        this.movieId = movieId;
        this.movieName = movieName;
        this.genre = genre;
        this.director = director;
        this.releaseYear = releaseYear;
        this.budget = budget;
        this.hero = hero;
        this.hit = hit;
    }

    public void getMovieDetails() {

        System.out.println("Movie Id: " + movieId);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Genre: " + genre);
        System.out.println("Director: " + director);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Budget: " + budget);
        System.out.println("Hero: " + hero);
        System.out.println("Hit: " + hit);
    }
}