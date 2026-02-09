class PaytmUserRegistration {

    static String mobile = "+91 9012345678";
    static boolean walletActive = true;

    public static void main(String[] args) {
        createUserAccount("paytm_user98", "445566", "OTP", "ptTok_91LM", "pt_55672");
    }

    static void createUserAccount(String username, String otp, String authMethod, String token, String userId) {

        System.out.println("Mobile: " + mobile);
        System.out.println("Wallet Active: " + walletActive);
        System.out.println("Username: " + username);
        System.out.println("OTP: " + otp);
        System.out.println("Auth Method: " + authMethod);
        System.out.println("Token: " + token);
        System.out.println("User ID: " + userId);
    }
}
