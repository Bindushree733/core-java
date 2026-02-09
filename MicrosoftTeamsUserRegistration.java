class MicrosoftTeamsUserRegistration {

    static String email = "bindushree.office@gmail.com";
    static int teamLimit = 5;

    public static void main(String[] args) {
        createUserAccount("bindushree_teams", "Teams@26BS", "Email", "mtTok_B26", "mt_26009");
    }

    static void createUserAccount(String username, String password, String authMethod, String token, String userId) {

        System.out.println("Email: " + email);
        System.out.println("Team Limit: " + teamLimit);
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("Auth Method: " + authMethod);
        System.out.println("Token: " + token);
        System.out.println("User ID: " + userId);
    }
}
