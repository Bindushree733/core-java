class Project {

    int projectId;
    String projectName;
    String client;
    String technology;
    int durationMonths;
    double budget;
    String manager;
    boolean completed;

    Project(int projectId, String projectName, String client,
            String technology, int durationMonths,
            double budget, String manager, boolean completed) {

        this.projectId = projectId;
        this.projectName = projectName;
        this.client = client;
        this.technology = technology;
        this.durationMonths = durationMonths;
        this.budget = budget;
        this.manager = manager;
        this.completed = completed;
    }

    public void getProjectDetails() {

        System.out.println("Project Id: " + projectId);
        System.out.println("Project Name: " + projectName);
        System.out.println("Client: " + client);
        System.out.println("Technology: " + technology);
        System.out.println("Duration Months: " + durationMonths);
        System.out.println("Budget: " + budget);
        System.out.println("Manager: " + manager);
        System.out.println("Completed: " + completed);
    }
}