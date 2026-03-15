class Project{

	int projectId;
	String projectName;
	String client;
	String technology;
	int durationMonths;
	double budget;
	String manager;
	boolean completed;

	public void getProjectDetails(){

		System.out.println("Project Id: "+this.projectId);
		System.out.println("Project Name: "+this.projectName);
		System.out.println("Client: "+this.client);
		System.out.println("Technology: "+this.technology);
		System.out.println("Duration Months: "+this.durationMonths);
		System.out.println("Budget: "+this.budget);
		System.out.println("Manager: "+this.manager);
		System.out.println("Completed: "+this.completed);
	}
}