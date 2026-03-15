class Doctor{
	int doctorId;
	String doctorName;
	String role;
	String specialization;
	String experiance;
	double fees;
	
	public void getDoctorDetails(){
		System.out.println("the doctor id is"+this.doctorId);
		System.out.println("the doctor name is"+this.doctorName);
		System.out.println("the role of the doctor is"+this.role);
		System.out.println("the doctor specalization is"+this.specialization);
		System.out.println("the doctor experience is"+this.experiance);
		System.out.println("the fees is"+this.fees);
	}
}
