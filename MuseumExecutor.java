class MuseumExecutor {
    public static void main(String[] args){

        Museum museum = new Museum();

        museum.addMonument("Taj Mahal");
        museum.addMonument("Qutub Minar");
        museum.addMonument("Red Fort");
        museum.addMonument("India Gate");
        museum.addMonument("Hampi Ruins");
        museum.addMonument("Mysore Palace");
        museum.addMonument("Charminar");
        museum.addMonument("Gateway of India");
        museum.addMonument("Ajanta Caves");
        museum.addMonument("Ellora Caves");
        museum.addMonument("Konark Sun Temple");
        museum.addMonument("Golden Temple");
        museum.addMonument("Sanchi Stupa");
        museum.addMonument("Meenakshi Temple");
        museum.addMonument("Victoria Memorial");
        museum.addMonument("Gol Gumbaz");

        System.out.println("Historical Monuments List:");
        museum.getMonuments();
    }
}