class Policy {

    int policyId;
    String policyName;
    String department;
    String launchYear;
    double budget;
    String targetGroup;
    boolean active;
    String objective;

    Policy(int policyId, String policyName, String department,
           String launchYear, double budget, String targetGroup,
           boolean active, String objective) {

        this.policyId = policyId;
        this.policyName = policyName;
        this.department = department;
        this.launchYear = launchYear;
        this.budget = budget;
        this.targetGroup = targetGroup;
        this.active = active;
        this.objective = objective;
    }

    public void getPolicyDetails() {

        System.out.println("Policy Id: " + policyId);
        System.out.println("Policy Name: " + policyName);
        System.out.println("Department: " + department);
        System.out.println("Launch Year: " + launchYear);
        System.out.println("Budget: " + budget);
        System.out.println("Target Group: " + targetGroup);
        System.out.println("Active: " + active);
        System.out.println("Objective: " + objective);
    }
}