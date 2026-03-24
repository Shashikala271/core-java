class Wonderla {

    String waterGames[] = new String[25];
    int index;

    public boolean addWaterGame(String waterGame){

        boolean isWaterGameAdded = false;

        if(waterGame != null && !waterGame.isEmpty()){
            waterGames[index] = waterGame;
            index++;
            isWaterGameAdded = true;
        } else {
            System.out.println("Provide valid waterGame!!");
        }

        return isWaterGameAdded;
    }

    public void getWaterGameDetails(){

        for(String waterGame : waterGames){
            System.out.println("Water games are : " + waterGame);
        }
    }
}