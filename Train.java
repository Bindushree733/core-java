class Train{

int trainId;
String trainName;
String source;
String destination;
int boggyCount;
double ticketPrice;

Boggy boggy;

public void getBoggyDetails(){

System.out.println("Train Id: "+trainId);
System.out.println("Train Name: "+trainName);
System.out.println("Source: "+source);
System.out.println("Destination: "+destination);
System.out.println("Boggy Count: "+boggyCount);
System.out.println("Ticket Price: "+ticketPrice);

this.boggy.getBoggyDetails();

System.out.println("--------------------------------");
}
}

