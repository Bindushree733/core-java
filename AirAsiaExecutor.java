class AirAsiaExecutor {

    public static void main(String[] args){

        AirAsia airAsia = new AirAsia();

        airAsia.addPassenger("Kiran Kumar");
        airAsia.addPassenger("Rohit Kumar");
        airAsia.addPassenger("Rahul Sharma");
        airAsia.addPassenger("Priya Reddy");
        airAsia.addPassenger("Amit Verma");
        airAsia.addPassenger("Sneha Patil");
        airAsia.addPassenger("Swathi Rao");
        airAsia.addPassenger("Anjali Mehta");
        airAsia.addPassenger("Deepika Iyer");
        airAsia.addPassenger("Pooja Singh");
        airAsia.addPassenger("Arjun Nair");
        airAsia.addPassenger("Neha Gupta");
        airAsia.addPassenger("Vikram Joshi");
        airAsia.addPassenger("Sunita Mishra");
        airAsia.addPassenger("Suresh Babu");
        airAsia.addPassenger("Meena Nair");
        airAsia.addPassenger("Manoj Shetty");
        airAsia.addPassenger("Lakshmi Devi");
        airAsia.addPassenger("Rakesh Yadav");
        airAsia.addPassenger("Divya Sharma");
        airAsia.addPassenger("Karthik Reddy");
        airAsia.addPassenger("Shalini Verma");
        airAsia.addPassenger("Naveen Kumar");
        airAsia.addPassenger("Harsha Vardhan");
        airAsia.addPassenger("Yash Gupta");
        airAsia.addPassenger("Rajesh Khanna");
        airAsia.addPassenger("Geeta Kapoor");
        airAsia.addPassenger("Anil Kapoor");
        airAsia.addPassenger("Prakash Gowda");
        airAsia.addPassenger("Tejaswini Patil");

        System.out.println("AirAsia Passenger List:");
        airAsia.getPassengers();

        int i = 10;
        String name = airAsia.getPassengerByIndex(i);
        System.out.println("the passenger at index " + i + " is " + name);

        String passenger = "Amit Verma";
        int index = airAsia.getIndexByPassenger(passenger);
        System.out.println("the index at " + passenger + " is " + index);

       
        boolean updated = airAsia.updatePassenger("Amit Verma", "Amit Verma Updated");
        System.out.println("Passenger updated: " + updated);

     
        boolean deleted = airAsia.deletePassenger("Rohit Kumar");
        System.out.println("Passenger deleted: " + deleted);

     
        System.out.println("Final Passenger List:");
        airAsia.getPassengers();
		
		
		AirAsia airAsia1=new AirAsia();
		String passengersName[]={"Aarav", "Vivaan", "Aditya", "Arjun", "Krishna","Ishaan", "Rohan", "Karthik", "Rahul", "Ankit",
    "Varun", "Siddharth", "Manish", "Nikhil", "Harsha","Tejas", "Pranav", "Yash", "Akash", "Deepak",
    "Rakesh", "Suraj", "Vikram", "Amit", "Rajesh","Kiran", "Pavan", "Shyam", "Gaurav", "Mohit"};
		
		airAsia1.createPassengers(passengersName,30);
		airAsia1.getPassengesList();
    }
}