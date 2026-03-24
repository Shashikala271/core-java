class RCB {

    String playerNames[] = new String[15];
    int index;

    public boolean addPlayerName(String playerName){

        boolean isPlayerAdded = false;

        if(playerName != null && !playerName.isEmpty()){
            playerNames[index] = playerName;
            index++;
            isPlayerAdded = true;
        } else {
            System.out.println("Provide valid playerName!!");
        }

        return isPlayerAdded;
    }

    public void getPlayerNameDetails(){

        for(String playerName : playerNames){
            System.out.println("Player names are : " + playerName);
        }
    }
}