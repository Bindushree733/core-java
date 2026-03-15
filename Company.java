class Company{

	int companyId;
	String companyName;
	String location;
	int establishedYear;
	String founder;
	int employees;
	double revenue;
	int rating;

	Project project;

	public void getProjectDetails(){

		System.out.println("Company Id: "+this.companyId);
		System.out.println("Company Name: "+this.companyName);
		System.out.println("Location: "+this.location);
		System.out.println("Established Year: "+this.establishedYear);
		System.out.println("Founder: "+this.founder);
		System.out.println("Employees: "+this.employees);
		System.out.println("Revenue: "+this.revenue);
		System.out.println("Rating: "+this.rating);

		this.project.getProjectDetails();

		System.out.println("------------------------------------");
	}
}