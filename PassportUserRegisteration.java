class PassportUserRegisteration {

    static int dcdrLocation = 5;
    static String email = "bindushreebe@gmail.com";

    public static void main(String[] passportUserRegistration) {

       
        createUserAccount("yes", "mBYFwj//zm67jkk", "Password", "9fghjdkvmjku0879", "bindushreebe@gmail.com");
    }

   
    static void createUserAccount(String emailLoginSame, String password, String registrationAuthMethod, String token, String userId) {

        System.out.println("The DCDR Location is: " + dcdrLocation);
        System.out.println("Email Login Same: " + emailLoginSame);
        System.out.println("Password: " + password);
        System.out.println("Registration Auth Method: " + registrationAuthMethod);
        System.out.println("Token: " + token);
        System.out.println("User ID: " + userId);
    }
}
