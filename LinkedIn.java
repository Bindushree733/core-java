class LinkedIn {

    int linkedInId;
    String platformName;
    String founder;
    int establishedYear;
    String headquarters;
    int totalUsers;
    String ceo;
    int rating;

    Profile profile;

    LinkedIn(int linkedInId, String platformName, String founder,
             int establishedYear, String headquarters,
             int totalUsers, String ceo,
             int rating, Profile profile) {

        this.linkedInId = linkedInId;
        this.platformName = platformName;
        this.founder = founder;
        this.establishedYear = establishedYear;
        this.headquarters = headquarters;
        this.totalUsers = totalUsers;
        this.ceo = ceo;
        this.rating = rating;
        this.profile = profile;
    }

    public void getProfileDetails() {

        System.out.println("LinkedIn Id: " + linkedInId);
        System.out.println("Platform Name: " + platformName);
        System.out.println("Founder: " + founder);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Headquarters: " + headquarters);
        System.out.println("Total Users: " + totalUsers);
        System.out.println("CEO: " + ceo);
        System.out.println("Rating: " + rating);

        profile.getProfileDetails();

        System.out.println("------------------------------------");
    }
}