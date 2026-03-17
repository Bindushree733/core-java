class CompanyExecutor {

    public static void main(String[] args) {

        Company c1 = new Company(1, "Infosys", "Bangalore", 1981,
                "Narayana Murthy", 350000, 180000000, 5,
                new Project(101, "Banking System", "HDFC", "Java", 12, 2000000, "Arjun", true));

        Company c2 = new Company(2, "TCS", "Mumbai", 1968,
                "JRD Tata", 600000, 220000000, 5,
                new Project(102, "Healthcare App", "Apollo", "Python", 10, 1500000, "Ravi", false));

        Company c3 = new Company(3, "Wipro", "Bangalore", 1945,
                "Azim Premji", 250000, 120000000, 4,
                new Project(103, "Retail Management", "Reliance", "Spring Boot", 8, 1000000, "Sneha", true));

        Company c4 = new Company(4, "Google", "California", 1998,
                "Larry Page", 180000, 300000000, 5,
                new Project(104, "Search Engine AI", "Internal", "ML", 18, 5000000, "John", false));

        Company c5 = new Company(5, "Microsoft", "Washington", 1975,
                "Bill Gates", 220000, 280000000, 5,
                new Project(105, "Cloud Platform", "Azure", ".NET", 14, 4500000, "David", false));

        c1.getProjectDetails();
        c2.getProjectDetails();
        c3.getProjectDetails();
        c4.getProjectDetails();
        c5.getProjectDetails();
    }
}