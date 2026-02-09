class Spotify {
    public static void main(String[] args) {

        // invoke method
        createUserAccount("bindushree@gmail.com",101,"Bindushree","BE","bindu_26","Bindu@123",
            "Bindu@123","Premium",9876543210L,"26-08-2004","India",12,true
        );
    }

    static void createUserAccount(
        String emailId,
        int userId,
        String firstName,
        String lastName,
        String userName,
        String password,
        String repeatPassword,
        String subscriptionType,
        long phoneNo,
        String dob,
        String country,
        int totalPlaylists,
        boolean isActive
    ) {

        System.out.println("Spotify User Account Details:");
        System.out.println("Email Id: " + emailId);
        System.out.println("User Id: " + userId);
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("User Name: " + userName);
        System.out.println("Password: " + password);
        System.out.println("Repeat Password: " + repeatPassword);
        System.out.println("Subscription Type: " + subscriptionType);
        System.out.println("Phone No: " + phoneNo);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Country: " + country);
        System.out.println("Total Playlists: " + totalPlaylists);
        System.out.println("Account Active: " + isActive);
    }
}
