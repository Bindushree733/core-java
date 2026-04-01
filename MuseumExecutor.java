class MuseumExecutor {

    public static void main(String[] args){

        Museum museum = new Museum();

        museum.addMonument("Taj Mahal");
        museum.addMonument("Qutub Minar");
        museum.addMonument("Red Fort");
        museum.addMonument("Mysore Palace");
        museum.addMonument("Hampi");
        museum.addMonument("Gateway of India");
        museum.addMonument("Charminar");
        museum.addMonument("India Gate");
        museum.addMonument("Golden Temple");
        museum.addMonument("Konark Sun Temple");
        museum.addMonument("Ajanta Caves");
        museum.addMonument("Ellora Caves");
        museum.addMonument("Meenakshi Temple");
        museum.addMonument("Sanchi Stupa");
        museum.addMonument("Lotus Temple");
        museum.addMonument("Victoria Memorial");

        System.out.println("Historical Monuments List:");
        museum.getMonuments();

        int i = 4;
        String name = museum.getMonumentByIndex(i);
        System.out.println("the monument at index " + i + " is " + name);

        String monument = "Taj Mahal";
        int index = museum.getIndexByMonument(monument);
        System.out.println("the index at " + monument + " is " + index);

      
        boolean updated = museum.updateMonument("Taj Mahal", "Taj Mahal Updated");
        System.out.println("Monument updated: " + updated);

       
        boolean deleted = museum.deleteMonument("Hampi");
        System.out.println("Monument deleted: " + deleted);

        
        System.out.println("Final Monument List:");
        museum.getMonuments();
		
		Museum museum1 = new Museum();

        String monuments[] = {
            "TajMahal", "QutubMinar", "RedFort", "IndiaGate",
            "Hampi", "AjantaCaves", "ElloraCaves", "Charminar",
            "MysorePalace", "GatewayOfIndia", "KonarkSunTemple",
            "SanchiStupa", "GolGumbaz", "VictoriaMemorial",
            "MeenakshiTemple", "LotusTemple"
        };

        museum1.createHistoricalMonuments(monuments, 16);
        museum1.getHistoricalMonuments();
    }
}