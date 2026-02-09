class PhonePeUserRegistration {

    static String mobile = "+91 9900887766";
    static boolean upiEnabled = true;

    public static void main(String[] args) {
        createUserAccount("bindushree_upi", "615402", "UPI PIN", "ppTok_B26", "pp_26155");
    }

    static void createUserAccount(String username, String pin, String authMethod, String token, String userId) {

        System.out.println("Mobile: " + mobile);
        System.out.println("UPI Enabled: " + upiEnabled);
        System.out.println("Username: " + username);
        System.out.println("UPI PIN: " + pin);
        System.out.println("Auth Method: " + authMethod);
        System.out.println("Token: " + token);
        System.out.println("User ID: " + userId);
    }
}
