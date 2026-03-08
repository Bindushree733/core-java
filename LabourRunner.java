
class LabourRunner {
    public static void main(String[] args) {

        Labour l1 = new Labour();
        l1.name = "Ravi";
        l1.salary = 15000;
        l1.idProofs = new String[]{"Aadhar","PAN"};

        Labour l2 = new Labour();
        l2.name = "Suresh";
        l2.salary = 17000;
        l2.idProofs = new String[]{"Aadhar","DL"};

        Labour l3 = new Labour();
        l3.name = "Mahesh";
        l3.salary = 18000;
        l3.idProofs = new String[]{"PAN","VoterID"};

        Labour l4 = new Labour();
        l4.name = "Ramesh";
        l4.salary = 16000;
        l4.idProofs = new String[]{"Aadhar","Passport"};

        System.out.println(l1.name + " " + l1.salary);
        for(String proof : l1.idProofs){
            System.out.println(proof);
        }

        System.out.println(l2.name + " " + l2.salary);
        for(String proof : l2.idProofs){
            System.out.println(proof);
        }

        System.out.println(l3.name + " " + l3.salary);
        for(String proof : l3.idProofs){
            System.out.println(proof);
        }

        System.out.println(l4.name + " " + l4.salary);
        for(String proof : l4.idProofs){
            System.out.println(proof);
        }
    }
}