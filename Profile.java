class Profile{

	int profileId;
	String userName;
	String designation;
	String company;
	int connections;
	String skills;
	String location;
	boolean verified;

	public void getProfileDetails(){

		System.out.println("Profile Id: "+this.profileId);
		System.out.println("User Name: "+this.userName);
		System.out.println("Designation: "+this.designation);
		System.out.println("Company: "+this.company);
		System.out.println("Connections: "+this.connections);
		System.out.println("Skills: "+this.skills);
		System.out.println("Location: "+this.location);
		System.out.println("Verified: "+this.verified);
	}
}