class IplMethodRunner{

public static void main(String[] info){

Rcb rcb = new Rcb();

Ipl ipl=new Ipl();

ipl.createTeam(2, rcb);

rcb.teamId=12;
rcb.teamName="RCB";
rcb.playerName="Virat";


ipl.getDetails();	
}


}