class Company {

    int companyId;
    String companyName;
    String location;
    int establishedYear;
    String founder;
    int employees;
    double revenue;
    int rating;

    Project project;

    Company(int companyId, String companyName, String location,
            int establishedYear, String founder,
            int employees, double revenue,
            int rating, Project project) {

        this.companyId = companyId;
        this.companyName = companyName;
        this.location = location;
        this.establishedYear = establishedYear;
        this.founder = founder;
        this.employees = employees;
        this.revenue = revenue;
        this.rating = rating;
        this.project = project;
    }

    public void getProjectDetails() {

        System.out.println("Company Id: " + companyId);
        System.out.println("Company Name: " + companyName);
        System.out.println("Location: " + location);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Founder: " + founder);
        System.out.println("Employees: " + employees);
        System.out.println("Revenue: " + revenue);
        System.out.println("Rating: " + rating);

        project.getProjectDetails();

        System.out.println("------------------------------------");
    }
}