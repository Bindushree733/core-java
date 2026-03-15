class LinkedIn{

	int linkedInId;
	String platformName;
	String founder;
	int establishedYear;
	String headquarters;
	int totalUsers;
	String ceo;
	int rating;

	Profile profile;

	public void getProfileDetails(){

		System.out.println("LinkedIn Id: "+this.linkedInId);
		System.out.println("Platform Name: "+this.platformName);
		System.out.println("Founder: "+this.founder);
		System.out.println("Established Year: "+this.establishedYear);
		System.out.println("Headquarters: "+this.headquarters);
		System.out.println("Total Users: "+this.totalUsers);
		System.out.println("CEO: "+this.ceo);
		System.out.println("Rating: "+this.rating);

		this.profile.getProfileDetails();

		System.out.println("------------------------------------");
	}
}