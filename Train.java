class Train {

    int trainNo;
    int coaches;
    int capacity;
    int speed;
    int platformNo;
    int enginePower;
    int distance;
    int travelTime;
    int ticketPrice;
    int stops;
    int year;
    int routeNo;

    
    Train() {
        System.out.println("Default Constructor Called");
    }

   
    Train(int trainNo, int coaches, int capacity, int speed, int platformNo,
          int enginePower, int distance, int travelTime, int ticketPrice,
          int stops, int year, int routeNo) {

        this.trainNo = trainNo;
        this.coaches = coaches;
        this.capacity = capacity;
        this.speed = speed;
        this.platformNo = platformNo;
        this.enginePower = enginePower;
        this.distance = distance;
        this.travelTime = travelTime;
        this.ticketPrice = ticketPrice;
        this.stops = stops;
        this.year = year;
        this.routeNo = routeNo;
    }
}

