class StateExecutor {
    public static void main(String[] args){

        State state = new State();

        state.addHighway("NH44");
        state.addHighway("NH48");
        state.addHighway("NH75");
        state.addHighway("NH275");
        state.addHighway("NH50");
        state.addHighway("NH67");
        state.addHighway("NH69");
        state.addHighway("NH206");
        state.addHighway("NH766");

        System.out.println("State Highway List:");
        state.getHighways();
    }
}