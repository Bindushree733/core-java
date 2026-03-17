class CafeCoffeeDay {

    int cafeId;
    String cafeName;
    String location;
    String founder;
    int establishedYear;
    int totalBranches;
    String headquarters;
    int rating;

    Coffee coffee;

    CafeCoffeeDay(int cafeId, String cafeName, String location,
                  String founder, int establishedYear, int totalBranches,
                  String headquarters, int rating, Coffee coffee) {

        this.cafeId = cafeId;
        this.cafeName = cafeName;
        this.location = location;
        this.founder = founder;
        this.establishedYear = establishedYear;
        this.totalBranches = totalBranches;
        this.headquarters = headquarters;
        this.rating = rating;
        this.coffee = coffee;
    }

    public void getCoffeeDetails() {

        System.out.println("Cafe Id: " + cafeId);
        System.out.println("Cafe Name: " + cafeName);
        System.out.println("Location: " + location);
        System.out.println("Founder: " + founder);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Total Branches: " + totalBranches);
        System.out.println("Headquarters: " + headquarters);
        System.out.println("Rating: " + rating);

        coffee.getCoffeeDetails();

        System.out.println("--------------------------------------");
    }
}