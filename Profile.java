class Profile {

    int profileId;
    String userName;
    String designation;
    String company;
    int connections;
    String skills;
    String location;
    boolean verified;

    Profile(int profileId, String userName, String designation,
            String company, int connections, String skills,
            String location, boolean verified) {

        this.profileId = profileId;
        this.userName = userName;
        this.designation = designation;
        this.company = company;
        this.connections = connections;
        this.skills = skills;
        this.location = location;
        this.verified = verified;
    }

    public void getProfileDetails() {

        System.out.println("Profile Id: " + profileId);
        System.out.println("User Name: " + userName);
        System.out.println("Designation: " + designation);
        System.out.println("Company: " + company);
        System.out.println("Connections: " + connections);
        System.out.println("Skills: " + skills);
        System.out.println("Location: " + location);
        System.out.println("Verified: " + verified);
    }
}