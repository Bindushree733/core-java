public class PatientExecutor {

    public static void main(String[] args) {

        
        Patient.sick();
        Mobile.register("Ravi", "Fever", "ravi@gmail.com", 9876543210L);
        Reception.book("Ravi", "Fever", "ravi@gmail.com", 9876543210L);
        Hospital.bookAppointment("Ravi", "Fever");
        Nurse.basicCheck("Ravi", "Fever", 120, false);
        Doctor.treat("Ravi", "Fever");

        
        Patient.sick();
        Mobile.register("Anita", "Headache", "anita@gmail.com", 9123456780L);
        Reception.book("Anita", "Headache", "anita@gmail.com", 9123456780L);
        Hospital.bookAppointment("Anita", "Headache");
        Nurse.basicCheck("Anita", "Headache", 130, false);
        Doctor.treat("Anita", "Headache");

       
        Patient.sick();
        Mobile.register("Kiran", "Diabetes", "kiran@gmail.com", 9988776655L);
        Reception.book("Kiran", "Diabetes", "kiran@gmail.com", 9988776655L);
        Hospital.bookAppointment("Kiran", "Diabetes");
        Nurse.basicCheck("Kiran", "Diabetes", 140, true);
        Doctor.treat("Kiran", "Diabetes");

        
        Patient.sick();
        Mobile.register("Sneha", "Cold", "sneha@gmail.com", 9012345678L);
        Reception.book("Sneha", "Cold", "sneha@gmail.com", 9012345678L);
        Hospital.bookAppointment("Sneha", "Cold");
        Nurse.basicCheck("Sneha", "Cold", 118, false);
        Doctor.treat("Sneha", "Cold");

        
        Patient.sick();
        Mobile.register("Arjun", "High BP", "arjun@gmail.com", 9090909090L);
        Reception.book("Arjun", "High BP", "arjun@gmail.com", 9090909090L);
        Hospital.bookAppointment("Arjun", "High BP");
        Nurse.basicCheck("Arjun", "High BP", 160, false);
        Doctor.treat("Arjun", "High BP");

    }
}