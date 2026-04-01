class GoaExecutor {

    public static void main(String[] args){

        Goa goa = new Goa();

        goa.addBeach("Baga Beach");
        goa.addBeach("Calangute Beach");
        goa.addBeach("Anjuna Beach");
        goa.addBeach("Vagator Beach");
        goa.addBeach("Colva Beach");
        goa.addBeach("Palolem Beach");
        goa.addBeach("Candolim Beach");
        goa.addBeach("Morjim Beach");
        goa.addBeach("Arambol Beach");
        goa.addBeach("Miramar Beach");
        goa.addBeach("Dona Paula Beach");
        goa.addBeach("Sinquerim Beach");
        goa.addBeach("Agonda Beach");
        goa.addBeach("Benaulim Beach");
        goa.addBeach("Majorda Beach");
        goa.addBeach("Butterfly Beach");
        goa.addBeach("Ashwem Beach");
        goa.addBeach("Cavelossim Beach");
        goa.addBeach("Betalbatim Beach");

        System.out.println("Goa Beaches List:");
        goa.getBeaches();

        int i = 6;
        String name = goa.getBeachByIndex(i);
        System.out.println("the beach at index " + i + " is " + name);

        String beach = "Baga Beach";
        int index = goa.getIndexByBeach(beach);
        System.out.println("the index at " + beach + " is " + index);

     
        boolean updated = goa.updateBeach("Baga Beach", "Baga Beach Updated");
        System.out.println("Beach updated: " + updated);


        boolean deleted = goa.deleteBeach("Colva Beach");
        System.out.println("Beach deleted: " + deleted);

     
        System.out.println("Final Beach List:");
        goa.getBeaches();
		
		Goa goa1 = new Goa();

        String beaches[] = {
            "Baga", "Calangute", "Anjuna", "Vagator", "Colva",
            "Palolem", "Candolim", "Morjim", "Arambol", "Agonda",
            "Sinquerim", "Miramar", "DonaPaula", "Butterfly",
            "Majorda", "Betalbatim", "Cavelossim", "Varca", "Mandrem"
        };

        goa1.createBeachNames(beaches, 19);
        goa1.getBeachNames();
    }
    }
	
	
