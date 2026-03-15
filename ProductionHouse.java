class ProductionHouse{

	int houseId;
	String houseName;
	String location;
	int establishedYear;
	String founder;
	int totalMovies;
	double revenue;
	int rating;

	Movie movie;

	public void getMovieDetails(){

		System.out.println("ProductionHouse Id: "+this.houseId);
		System.out.println("ProductionHouse Name: "+this.houseName);
		System.out.println("Location: "+this.location);
		System.out.println("Established Year: "+this.establishedYear);
		System.out.println("Founder: "+this.founder);
		System.out.println("Total Movies: "+this.totalMovies);
		System.out.println("Revenue: "+this.revenue);
		System.out.println("Rating: "+this.rating);

		this.movie.getMovieDetails();

		System.out.println("------------------------------------");
	}
}