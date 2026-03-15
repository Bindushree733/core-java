class HospitalExecutor{
	public static void main(String[] args){
		Hospital hospital=new Hospital();
		hospital.hospitalId=1;
		hospital.hospitalName="apolo";
		hospital.hospitalAddress="banglore";
		hospital.branches=2;
		
		
		
		Doctor doctor=new Doctor();
		doctor.doctorId=2;
		doctor.doctorName="ram";
		doctor.role="Assistant doctor";
		doctor.specialization="cardiologist";
		doctor.experiance="30 years";
		doctor.fees=2800.00;
		hospital.doctor=doctor;
		
		Hospital hospital1=new Hospital();
		hospital1.hospitalId=2;
		hospital1.hospitalName="GM";
		hospital1.hospitalAddress="manglore";
		hospital1.branches=5;
		
		Doctor doctor1=new Doctor();
		doctor1.doctorId=3;
		doctor1.doctorName="arjun";
		doctor1.role="specialist";
		doctor1.specialization="neurologist";
		doctor1.experiance="10 years";
		doctor1.fees=2000.00;
		hospital1.doctor=doctor1;
		
		Hospital hospital2=new Hospital();
		hospital2.hospitalId=3;
		hospital2.hospitalName="forties";
		hospital2.hospitalAddress="Chickmagluru";
		hospital2.branches=3;
		
		Doctor doctor2=new Doctor();
		doctor2.doctorId=4;
		doctor2.doctorName="Aryan";
		doctor2.role="Assistent doctor";
		doctor2.specialization="gynacologist";
		doctor2.experiance="20 years";
		doctor2.fees=12000.00;
		hospital2.doctor=doctor2;
		
		Hospital hospital3=new Hospital();
		hospital3.hospitalId=3;
		hospital3.hospitalName="spandana";
		hospital3.hospitalAddress="Mysore";
		hospital3.branches=3;
		
		Doctor doctor3=new Doctor();
		doctor3.doctorId=4;
		doctor3.doctorName="Arun";
		doctor3.role="Assistent doctor";
		doctor3.specialization="pediatrition";
		doctor3.experiance="2 years";
		doctor3.fees=2000.00;
		hospital3.doctor=doctor3;
		
		
		
		
		hospital.getDoctorDetails();
		hospital1.getDoctorDetails();
		hospital2.getDoctorDetails();
		hospital3.getDoctorDetails();
	}
}

		