class Mobile {

    public static void register(String patientName, String symptom, String email, long mobile) {
		System.out.println("regestration stareted");
		
		Reception.book(patientName,symptom,email,mobile);
		System.out.println("registration ended");

        
    }
}