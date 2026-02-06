class ShoppingMall {
    public static void main(String[] shoppingMall) {

        String mallName = "Orion Mall";
        String manager = "Sandeep";
        String city = "Bangalore";

        String shops[] = {"Zara","Pantaloons","Reliance Trends"};
        String foodCourts[] = {"McDonalds","KFC","Dominos"};

       
        String cinemas[] = {"PVR","INOX","Cinepolis"};
        
        String events[] = {"Fashion Show","Live Music","Food Festival"};

        System.out.println("The Shopping Mall info is:");
        System.out.println("Mall Name: " + mallName);
        System.out.println("Manager: " + manager);
        System.out.println("City: " + city);

        System.out.println("Shops count: " + shops.length);
        System.out.println("Shops available are:");
        for(String shop : shops){
            System.out.println(shop);
        }

        System.out.println("Food courts count: " + foodCourts.length);
        System.out.println("Food courts available are:");
        for(String food : foodCourts){
            System.out.println(food);
        }

        System.out.println("Cinemas count: " + cinemas.length);
        System.out.println("Cinemas available are:");
        for(String cinema : cinemas){
            System.out.println(cinema);
        }

        

        System.out.println("Events count: " + events.length);
        System.out.println("Events conducted are:");
        for(String event : events){
            System.out.println(event);
        }
    }
}
