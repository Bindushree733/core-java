class ProductionHouse {

    int houseId;
    String houseName;
    String location;
    int establishedYear;
    String founder;
    int totalMovies;
    double revenue;
    int rating;

    Movie movie;

    ProductionHouse(int houseId, String houseName, String location,
                    int establishedYear, String founder,
                    int totalMovies, double revenue,
                    int rating, Movie movie) {

        this.houseId = houseId;
        this.houseName = houseName;
        this.location = location;
        this.establishedYear = establishedYear;
        this.founder = founder;
        this.totalMovies = totalMovies;
        this.revenue = revenue;
        this.rating = rating;
        this.movie = movie;
    }

    public void getMovieDetails() {

        System.out.println("ProductionHouse Id: " + houseId);
        System.out.println("ProductionHouse Name: " + houseName);
        System.out.println("Location: " + location);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Founder: " + founder);
        System.out.println("Total Movies: " + totalMovies);
        System.out.println("Revenue: " + revenue);
        System.out.println("Rating: " + rating);

        movie.getMovieDetails();

        System.out.println("------------------------------------");
    }
}