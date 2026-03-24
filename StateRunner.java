class StateRunner {

    public static void main(String[] statesinfo){

        State state = new State();

        state.addHighwayName("NH 44");
        state.addHighwayName("NH 48");
        state.addHighwayName("NH 75");
        state.addHighwayName("NH 66");
        state.addHighwayName("NH 275");
        state.addHighwayName("NH 150A");
        state.addHighwayName("NH 766");
        state.addHighwayName("NH 167");
        state.addHighwayName("NH 369");

        state.getHighwayNameDetails();
    }
}