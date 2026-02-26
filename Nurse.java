class Nurse {

    public static void basicCheck(String patientName, String symptom, int bp, boolean sugar) {

        System.out.println("Nurse checking patient: " + patientName);
        System.out.println("Symptom: " + symptom);
        System.out.println("BP: " + bp);

        if (sugar == true) {
            System.out.println("Patient has sugar problem");
        } else {
            System.out.println("No sugar problem");
        }

        System.out.println("--------------------------------");
    }
}