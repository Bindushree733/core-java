class NetflixExecutor {
    public static void main(String[] args){

        Netflix netflix = new Netflix();

        netflix.addWebSeries("Stranger Things");
        netflix.addWebSeries("Money Heist");
        netflix.addWebSeries("Dark");
        netflix.addWebSeries("Wednesday");
        netflix.addWebSeries("Lucifer");
        netflix.addWebSeries("The Witcher");
        netflix.addWebSeries("Squid Game");
        netflix.addWebSeries("Narcos");
        netflix.addWebSeries("Peaky Blinders");
        netflix.addWebSeries("Breaking Bad");
        netflix.addWebSeries("Better Call Saul");
        netflix.addWebSeries("The Crown");
        netflix.addWebSeries("Ozark");
        netflix.addWebSeries("You");
        netflix.addWebSeries("Black Mirror");
        netflix.addWebSeries("Vikings");
        netflix.addWebSeries("Friends");
        netflix.addWebSeries("Sherlock");

        System.out.println("Web Series List:");
        netflix.getWebSeries();
    }
}