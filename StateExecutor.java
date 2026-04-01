class StateExecutor {

    public static void main(String[] args){

        State state = new State();

        state.addHighway("NH67");
        state.addHighway("NH206");
        state.addHighway("NH766");
        state.addHighway("NH44");
        state.addHighway("NH48");
        state.addHighway("NH69");
        state.addHighway("NH75");
        state.addHighway("NH275");
        state.addHighway("NH50");

        System.out.println("State Highway List:");
        state.getHighways();

        int i = 3;
        String name = state.getHighwayByIndex(i);
        System.out.println("the highway at index " + i + " is " + name);

        String highway = "NH44";
        int index = state.getIndexByHighway(highway);
        System.out.println("the index at " + highway + " is " + index);

       
        boolean updated = state.updateHighway("NH44", "NH44 Updated");
        System.out.println("Highway updated: " + updated);

     
        boolean deleted = state.deleteHighway("NH206");
        System.out.println("Highway deleted: " + deleted);

       
        System.out.println("Final Highway List:");
        state.getHighways();
		
		State state1 = new State();

        String highways[] = {
            "NH44", "NH48", "NH66", "NH75",
            "NH150", "NH275", "NH169", "NH73", "NH367"
        };

        state1.createHighwayNames(highways, 9);
        state1.getHighwayNames();
    }
}