class IplReferenceRunner{

public static void main(String[] info){



Ipl ipl= new Ipl();

Rcb rcb= new Rcb();

//ipl.rcb=rcb;// nedd to be used in main to get the actual values

//ipl.createTeam(2,rcb);
System.out.println(ipl.rcbId);
rcb.teamId=3;
rcb.teamName="RCB";
rcb.playerName="Virat";
ipl.getDetails();

}

	

}