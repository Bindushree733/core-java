class OrderSystem {

    public static void sendToKitchen(String order) {
        System.out.println("Sending order to kitchen: " + order);
        Kitchen.receiveOrder(order);
        System.out.println("Order sent to kitchen successfully");
    }
}