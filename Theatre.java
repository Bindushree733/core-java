class Theatre {
    public static void main(String[] theatre) {

        String theatreName = "PVR Cinemas";
        String owner = "INOX Group";
        String location = "Bangalore";

        String screens[] = {"Screen 1","Screen 2","Screen 3"};
        String movies[] = {"KGF","Kantara","Avatar"};

        System.out.println("The Theatre info is:");
        System.out.println("Theatre Name: " + theatreName);
        System.out.println("Owner: " + owner);
        System.out.println("Location: " + location);

        System.out.println("Screens count: " + screens.length);
        System.out.println("Screens available are:");
        for(String screen : screens){
            System.out.println(screen);
        }

        System.out.println("Movies count: " + movies.length);
        System.out.println("Movies running are:");
        for(String movie : movies){
            System.out.println(movie);
        }
    }
}
