class Government {

    int governmentId;
    String country;
    String leader;
    String party;
    int establishedYear;
    String capital;
    int totalStates;
    int rating;

    Policy policy;

    Government(int governmentId, String country, String leader,
               String party, int establishedYear, String capital,
               int totalStates, int rating, Policy policy) {

        this.governmentId = governmentId;
        this.country = country;
        this.leader = leader;
        this.party = party;
        this.establishedYear = establishedYear;
        this.capital = capital;
        this.totalStates = totalStates;
        this.rating = rating;
        this.policy = policy;
    }

    public void getPolicyDetails() {

        System.out.println("Government Id: " + governmentId);
        System.out.println("Country: " + country);
        System.out.println("Leader: " + leader);
        System.out.println("Party: " + party);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Capital: " + capital);
        System.out.println("Total States: " + totalStates);
        System.out.println("Rating: " + rating);

        policy.getPolicyDetails();

        System.out.println("------------------------------------");
    }
}