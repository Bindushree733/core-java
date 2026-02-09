class YouTubeUserRegistration {

    static String email = "bindushree.vlogs@gmail.com";
    static int channelLimit = 1;

    public static void main(String[] args) {
        createUserAccount("bindushree_vlogs", "Yt@Bindu26", "Email", "ytTok_B26", "yt_26199");
    }

    static void createUserAccount(String username, String password, String authMethod, String token, String userId) {

        System.out.println("Email: " + email);
        System.out.println("Channel Limit: " + channelLimit);
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("Auth Method: " + authMethod);
        System.out.println("Token: " + token);
        System.out.println("User ID: " + userId);
    }
}
