class Franchise{

	int franchiseId;
	String franchiseName;
	String teamOwner;
	String country;
	int drivers;
	double teamBudget;

	public void getFranchiseDetails(){

		System.out.println("The franchise id is "+this.franchiseId);
		System.out.println("The franchise name is "+this.franchiseName);
		System.out.println("The team owner is "+this.teamOwner);
		System.out.println("The country is "+this.country);
		System.out.println("The number of drivers is "+this.drivers);
		System.out.println("The team budget is "+this.teamBudget);
	}
}