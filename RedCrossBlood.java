class RedCrossBlood{
	public static void main(String[] bloodBank){
	
	//invoke method
	 createDonarAccount("bindushree@gmail.com",6778,"Bindu","Shree","bindu@123",6789,"Bindushree@26","Bindushree@26","26-08-2004");
	
	
	}
	
	static void createDonarAccount(String emailId,int donarId,String firstName,String lastNmae,
	String userName,int zipCode,String password,String repeatPassword,String dob){
	
	System.out.println("the emailId is"+emailId);
	System.out.println("the donarId is"+donarId);
	System.out.println("the firstName is"+firstName);
	System.out.println("the lastname is"+lastNmae);
	System.out.println("the userName is"+userName);
	System.out.println("the zipCode is"+zipCode);
	System.out.println("the password is"+password);
	System.out.println("the Repeatpassword is"+repeatPassword);
	System.out.println("the dob is"+dob);
	}
}