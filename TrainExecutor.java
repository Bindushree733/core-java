class TrainExecutor {

    public static void main(String[] args) {

        Train ref = new Train(101, 18, 1200, 110, 3, 5000, 350, 6, 250, 12, 2023, 45);

        System.out.println(ref.trainNo);
        System.out.println(ref.coaches);
        System.out.println(ref.capacity);
        System.out.println(ref.speed);
        System.out.println(ref.platformNo);
        System.out.println(ref.enginePower);
        System.out.println(ref.distance);
        System.out.println(ref.travelTime);
        System.out.println(ref.ticketPrice);
        System.out.println(ref.stops);
        System.out.println(ref.year);
        System.out.println(ref.routeNo);
    }
}