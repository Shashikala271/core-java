class  Ipl{
public static void main(String[] ipl){

 //String iplTeams[]={"RCB","CSK","MI","GT","LSG","RR","SRH","PBKS","KKR","DC"};//aarays

String rcb="RCB";
String csk="CSK";
String pbks="PBKS";

String iplTeams[]={rcb,csk,pbks};
String rcbFromArray=iplTeams[0];
String cskFromArray=iplTeams[1];
String pbksFromArray=iplTeams[2];


int size=iplTeams.length;
System.out.println("The list of ipl Teams are: "+size);
System.out.println(rcbFromArray+" "+cskFromArray+" "+pbksFromArray);


/*System.out.println(iplTeams);// gives reference value or address 
System.out.println(iplTeams[0]);
System.out.println(iplTeams.length);*/
 for(String iplTeam : iplTeams) System.out.println(iplTeam);// braces are optional if loop has only 1 statement


}
}