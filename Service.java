class Service{

	int serviceId;
	String serviceName;
	String category;
	double price;
	int durationMinutes;
	String stylistName;
	boolean appointmentRequired;
	String description;

	public void getServiceDetails(){

		System.out.println("Service Id: "+this.serviceId);
		System.out.println("Service Name: "+this.serviceName);
		System.out.println("Category: "+this.category);
		System.out.println("Price: "+this.price);
		System.out.println("Duration Minutes: "+this.durationMinutes);
		System.out.println("Stylist Name: "+this.stylistName);
		System.out.println("Appointment Required: "+this.appointmentRequired);
		System.out.println("Description: "+this.description);
	}
}