class CourseraUserRegistration {

    static String email = "bindushree.study@gmail.com";
    static boolean certificateEnabled = true;

    public static void main(String[] args) {
        createUserAccount("bindushree_study", "Study@26!", "Email", "crTok_B26", "cr_26188");
    }

    static void createUserAccount(String username, String password, String authMethod, String token, String userId) {

        System.out.println("Email: " + email);
        System.out.println("Certificate Enabled: " + certificateEnabled);
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("Auth Method: " + authMethod);
        System.out.println("Token: " + token);
        System.out.println("User ID: " + userId);
    }
}
