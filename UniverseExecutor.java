class UniverseExecutor {

    public static void main(String[] args){

        Universe universe = new Universe();

        universe.addGalaxy("Milky Way");
        universe.addGalaxy("Andromeda");
        universe.addGalaxy("Triangulum");
        universe.addGalaxy("Sombrero Galaxy");
        universe.addGalaxy("Whirlpool Galaxy");
        universe.addGalaxy("Pinwheel Galaxy");
        universe.addGalaxy("Cartwheel Galaxy");
        universe.addGalaxy("Black Eye Galaxy");
        universe.addGalaxy("Messier 81");
        universe.addGalaxy("Messier 82");
        universe.addGalaxy("NGC 1300");
        universe.addGalaxy("NGC 253");
        universe.addGalaxy("NGC 6744");
        universe.addGalaxy("Large Magellanic Cloud");
        universe.addGalaxy("Small Magellanic Cloud");
        universe.addGalaxy("Centaurus A");
        universe.addGalaxy("IC 1101");

        System.out.println("Galaxy List:");
        universe.getGalaxies();

        int i = 3;
        String name = universe.getGalaxyByIndex(i);
        System.out.println("the galaxy at index " + i + " is " + name);

        String galaxy = "Milky Way";
        int index = universe.getIndexByGalaxy(galaxy);
        System.out.println("the index at " + galaxy + " is " + index);

      
        boolean updated = universe.updateGalaxy("Milky Way", "Milky Way Updated");
        System.out.println("Galaxy updated: " + updated);

      
        boolean deleted = universe.deleteGalaxy("Andromeda");
        System.out.println("Galaxy deleted: " + deleted);

       
        System.out.println("Final Galaxy List:");
        universe.getGalaxies();
		
		Universe universe1 = new Universe();

        String galaxyNames[] = {
            "MilkyWay", "Andromeda", "Sombrero", "Whirlpool",
            "Pinwheel", "BlackEye", "Cartwheel", "Triangulum",
            "Cigar", "Sunflower", "CentaurusA", "Messier81",
            "Messier82", "NGC1300", "NGC6744", "IC1101", "HoagsObject"
        };

        universe1.createGalaxies(galaxyNames, 17);
        universe1.getGalaxiesNames();
    }
}