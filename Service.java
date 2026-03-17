class Service {

    int serviceId;
    String serviceName;
    String category;
    double price;
    int durationMinutes;
    String stylistName;
    boolean appointmentRequired;
    String description;

    Service(int serviceId, String serviceName, String category,
            double price, int durationMinutes, String stylistName,
            boolean appointmentRequired, String description) {

        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.category = category;
        this.price = price;
        this.durationMinutes = durationMinutes;
        this.stylistName = stylistName;
        this.appointmentRequired = appointmentRequired;
        this.description = description;
    }

    public void getServiceDetails() {

        System.out.println("Service Id: " + serviceId);
        System.out.println("Service Name: " + serviceName);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Duration Minutes: " + durationMinutes);
        System.out.println("Stylist Name: " + stylistName);
        System.out.println("Appointment Required: " + appointmentRequired);
        System.out.println("Description: " + description);
    }
}