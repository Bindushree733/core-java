class RCBExecutor {

    public static void main(String[] args){

        RCB rcb = new RCB();

        rcb.addPlayer("Virat Kohli");
        rcb.addPlayer("Anuj Rawat");
        rcb.addPlayer("Wanindu Hasaranga");
        rcb.addPlayer("Suyash Prabhudessai");
        rcb.addPlayer("Faf du Plessis");
        rcb.addPlayer("Harshal Patel");
        rcb.addPlayer("Glenn Maxwell");
        rcb.addPlayer("Mohammed Siraj");
        rcb.addPlayer("Rajat Patidar");
        rcb.addPlayer("Karn Sharma");
        rcb.addPlayer("Josh Hazlewood");
        rcb.addPlayer("Dinesh Karthik");
        rcb.addPlayer("Mahipal Lomror");
        rcb.addPlayer("Reece Topley");
        rcb.addPlayer("Shahbaz Ahmed");

        System.out.println("RCB Players List:");
        rcb.getPlayers();

        int i = 4;
        String name = rcb.getPlayerByIndex(i);
        System.out.println("the player at index " + i + " is " + name);

        String player = "Virat Kohli";
        int index = rcb.getIndexByPlayer(player);
        System.out.println("the index at " + player + " is " + index);

       
        boolean updated = rcb.updatePlayer("Virat Kohli", "King Kohli");
        System.out.println("Player updated: " + updated);

       
        boolean deleted = rcb.deletePlayer("Anuj Rawat");
        System.out.println("Player deleted: " + deleted);

      
        System.out.println("Final Player List:");
        rcb.getPlayers();
		
		RCB rcb1 = new RCB();

        String players[] = {
            "ViratKohli", "FafDuPlessis", "GlennMaxwell", "RajatPatidar",
            "DineshKarthik", "AnujRawat", "MahipalLomror", "ShahbazAhmed",
            "WaninduHasaranga", "HarshalPatel", "MohammedSiraj",
            "JoshHazlewood", "ReeceTopley", "KarnSharma", "SuyashPrabhudessai"
        };

        rcb1.createPlayerNames(players, 15);
        rcb1.getPlayerNames();
    }
}