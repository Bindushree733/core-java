class LinkedInExecutor {

    public static void main(String[] args) {

        LinkedIn l1 = new LinkedIn(1, "LinkedIn", "Reid Hoffman", 2003,
                "California", 900000000, "Ryan Roslansky", 5,
                new Profile(101, "Arjun", "Software Engineer", "Infosys", 500,
                        "Java, SQL", "Bangalore", true));

        LinkedIn l2 = new LinkedIn(2, "LinkedIn", "Reid Hoffman", 2003,
                "California", 900000000, "Ryan Roslansky", 5,
                new Profile(102, "Sneha", "Data Analyst", "TCS", 400,
                        "Python, PowerBI", "Hyderabad", true));

        LinkedIn l3 = new LinkedIn(3, "LinkedIn", "Reid Hoffman", 2003,
                "California", 900000000, "Ryan Roslansky", 5,
                new Profile(103, "Rahul", "Project Manager", "Wipro", 800,
                        "Management, Agile", "Mumbai", true));

        LinkedIn l4 = new LinkedIn(4, "LinkedIn", "Reid Hoffman", 2003,
                "California", 900000000, "Ryan Roslansky", 5,
                new Profile(104, "Priya", "UI Developer", "Google", 650,
                        "HTML, CSS, React", "Delhi", true));

        LinkedIn l5 = new LinkedIn(5, "LinkedIn", "Reid Hoffman", 2003,
                "California", 900000000, "Ryan Roslansky", 5,
                new Profile(105, "Kiran", "DevOps Engineer", "Amazon", 550,
                        "AWS, Docker", "Chennai", true));

        l1.getProfileDetails();
        l2.getProfileDetails();
        l3.getProfileDetails();
        l4.getProfileDetails();
        l5.getProfileDetails();
    }
}