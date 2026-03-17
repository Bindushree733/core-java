class HospitalExecutor{
	public static void main(String[] args){
		Doctor doctor=new Doctor();
		Hospital hospital=new Hospital(1,"apolo","banglore",2,doctor);
		hospital.hospitalId=1;
		hospital.hospitalName="apolo";
		hospital.hospitalAddress="banglore";
		hospital.branches=2;
		
		doctor.doctorId=2;
		doctor.doctorName="ram";
		doctor.role="Assistant doctor";
		doctor.specialization="cardiologist";
		doctor.experiance="30 years";
		doctor.fees=2800.00;
		hospital.doctor=doctor;
		
		Doctor doctor1=new Doctor();
		Hospital hospital1=new Hospital(2,"GM","manglore",5,doctor1);
		hospital1.hospitalId=2;
		hospital1.hospitalName="GM";
		hospital1.hospitalAddress="manglore";
		hospital1.branches=5;
		
		
		doctor1.doctorId=3;
		doctor1.doctorName="arjun";
		doctor1.role="specialist";
		doctor1.specialization="neurologist";
		doctor1.experiance="10 years";
		doctor1.fees=2000.00;
		hospital1.doctor=doctor1;
		
		
		Doctor doctor2=new Doctor();
		Hospital hospital2=new Hospital(3,"forties","Chickmagluru",3,doctor2);
		hospital2.hospitalId=3;
		hospital2.hospitalName="forties";
		hospital2.hospitalAddress="Chickmagluru";
		hospital2.branches=3;
		
		
		doctor2.doctorId=4;
		doctor2.doctorName="Aryan";
		doctor2.role="Assistent doctor";
		doctor2.specialization="gynacologist";
		doctor2.experiance="20 years";
		doctor2.fees=12000.00;
		hospital2.doctor=doctor2;
		
		Doctor doctor3=new Doctor();
		Hospital hospital3=new Hospital(3,"spandana","Mysore",3,doctor3);
		hospital3.hospitalId=3;
		hospital3.hospitalName="spandana";
		hospital3.hospitalAddress="Mysore";
		hospital3.branches=3;
		
		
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

		