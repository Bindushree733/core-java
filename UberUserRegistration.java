class UberUserRegistration {

    static String mobile = "+91 9123456789";
    static String city = "Bangalore";

    public static void main(String[] args) {
        createUserAccount("bindushree_ride", "832719", "Mobile OTP", "ubTok_BS26", "ub_26078");
    }

    static void createUserAccount(String username, String otp, String authMethod, String token, String userId) {

        System.out.println("Mobile: " + mobile);
        System.out.println("City: " + city);
        System.out.println("Username: " + username);
        System.out.println("OTP: " + otp);
        System.out.println("Auth Method: " + authMethod);
        System.out.println("Token: " + token);
        System.out.println("User ID: " + userId);
    }
}
