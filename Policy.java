class Policy{

	int policyId;
	String policyName;
	String department;
	String launchYear;
	double budget;
	String targetGroup;
	boolean active;
	String objective;

	public void getPolicyDetails(){

		System.out.println("Policy Id: "+this.policyId);
		System.out.println("Policy Name: "+this.policyName);
		System.out.println("Department: "+this.department);
		System.out.println("Launch Year: "+this.launchYear);
		System.out.println("Budget: "+this.budget);
		System.out.println("Target Group: "+this.targetGroup);
		System.out.println("Active: "+this.active);
		System.out.println("Objective: "+this.objective);
	}
}