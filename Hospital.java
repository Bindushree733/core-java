class Hospital {
    public static void main(String[] hospital) {

        String hospitalName = "Apollo Hospital";
        String address = "Karnataka";
		String departments[] = {"Cardiology","Neurology","Orthopedics"};
        String doctors[] = {"Dr. Arun","Dr. Mehta","Dr. Priya"};
		String wards[] = {"General Ward","ICU","Emergency","Private Ward"};
        String medicines[] = {"Paracetamol","Insulin","Antibiotics","Painkiller"};
        

        System.out.println("The Hospital info is:");
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Address: " + address);

        System.out.println("Departments count: " + departments.length);
        System.out.println("Departments available are:");
        for(String department : departments){
            System.out.println(department);
        }

        System.out.println("Doctors count: " + doctors.length);
        System.out.println("Doctors available are:");
        for(String doctor : doctors){
            System.out.println(doctor);
        }

        System.out.println("Wards count: " + wards.length);
        System.out.println("Wards available are:");
        for(String ward : wards){
            System.out.println(ward);
        }

        System.out.println("Medicines count: " + medicines.length);
        System.out.println("Medicines available are:");
        for(String medicine : medicines){
            System.out.println(medicine);
        }

        
    }
}
