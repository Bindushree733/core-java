class Hospital{
	int hospitalId;
	String hospitalName;
	String hospitalAddress;
	int branches;
	
	Doctor doctor;
	
	public void getDoctorDetails(){
		System.out.println("The hospital id is"+this.hospitalId);
		System.out.println("the hospital name is"+this.hospitalName);
		System.out.println("the hospital address is"+this.hospitalAddress);
		System.out.println("the hospital branches are"+this.branches);
		this.doctor.getDoctorDetails();
		System.out.println("----------------------------------------");
	}
	
}
