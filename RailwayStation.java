class RailwayStation {
    public static void main(String[] railwaystation) {

        String stationName = "Bangalore City Junction";
        String stationMaster = "Mahesh";
        String city = "Bangalore";

        String platforms[] = {"Platform 1","Platform 2","Platform 3"};
        String trains[] = {"Rajdhani","Shatabdi","Express"};

        System.out.println("The Railway Station info is:");
        System.out.println("Station Name: " + stationName);
        System.out.println("Station Master: " + stationMaster);
        System.out.println("City: " + city);

        System.out.println("Platforms count: " + platforms.length);
        System.out.println("Platforms available are:");
        for(String platform : platforms){
            System.out.println(platform);
        }

        System.out.println("Trains count: " + trains.length);
        System.out.println("Trains running are:");
        for(String train : trains){
            System.out.println(train);
        }
    }
}
