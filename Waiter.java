class Waiter {

    public static void takeOrder(String guestName, String order) {
        System.out.println("Taking order from " + guestName);
        OrderSystem.sendToKitchen(order);
        System.out.println("Order noted by waiter");
    }
}