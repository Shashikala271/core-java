class CricBuz {

    String teamNames[] = new String[8];
    int index;

    public boolean addTeamName(String teamName){

        boolean isTeamAdded = false;

        if(teamName != null && !teamName.isEmpty()){
            teamNames[index] = teamName;
            index++;
            isTeamAdded = true;
        } else {
            System.out.println("Provide valid teamName!!");
        }

        return isTeamAdded;
    }

    public void getTeamNameDetails(){

        for(String teamName : teamNames){
            System.out.println("Team names are : " + teamName);
        }
    }
}