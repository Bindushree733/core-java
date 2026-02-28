class TableManager {

    public static void seatGuest(String guestName, String order) {
        System.out.println("Seating guest: " + guestName);
        Waiter.takeOrder(guestName, order);
        System.out.println("Guest seated successfully");
    }
}