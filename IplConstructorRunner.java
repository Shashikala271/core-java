class IplConstructorRunner{

public static void main(String[] iplinfo){

Rcb rcb= new Rcb();

rcb.teamId=3;
rcb.teamName="RCB";
rcb.playerName="Surya";
Ipl ipl = new Ipl(2, rcb);

System.out.println(ipl.rcbId);





ipl.getDetails();

}
}