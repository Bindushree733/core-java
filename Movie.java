class Movie{

	int movieId;
	String movieName;
	String genre;
	String director;
	int releaseYear;
	double budget;
	String hero;
	boolean hit;

	public void getMovieDetails(){

		System.out.println("Movie Id: "+this.movieId);
		System.out.println("Movie Name: "+this.movieName);
		System.out.println("Genre: "+this.genre);
		System.out.println("Director: "+this.director);
		System.out.println("Release Year: "+this.releaseYear);
		System.out.println("Budget: "+this.budget);
		System.out.println("Hero: "+this.hero);
		System.out.println("Hit: "+this.hit);
	}
}