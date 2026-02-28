class Kitchen {

    public static void receiveOrder(String order) {
        System.out.println("Kitchen received order: " + order);
        HeadChef.cook(order);
        System.out.println("Kitchen finished processing order");
    }
}