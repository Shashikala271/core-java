class Ipl{

Rcb rcb= new Rcb();
int rcbId;


Ipl(){
	System.out.println("Instance Variable Initailization----------");
	
}

Ipl(int rcbId,Rcb rcb){
this.rcbId=rcbId;
this.rcb=rcb;// to assing the actual values 

}
public boolean createTeam(int rcbId, Rcb rcb){
	
	this.rcb=rcb;
boolean isTeamCreated=false;

boolean isTeamIdValid= false;
boolean isTeamNameValid=false;
boolean isPlayerNameValid=false;


if(rcb.teamId>0){
   isTeamIdValid=true;
}

if(rcb.teamName!=null&&!rcb.teamName.isEmpty()){
isTeamNameValid=true;

}
if(rcb.playerName!=null&&!rcb.playerName.isEmpty()){
isPlayerNameValid=true;
}

isTeamCreated=true;

return isTeamCreated;
}

public void getDetails(){

System.out.println("RCB Details : ");
System.out.println("Team id : "+rcb.teamId);
System.out.println("Team Name : "+rcb.teamName);
System.out.println("Player name : "+rcb.playerName);


}


}