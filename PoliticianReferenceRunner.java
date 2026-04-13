class PoliticianReferenceRunner{

public static void main(String[] politi){

Politician politician = new Politician();

Voter voter= new Voter();

politician.voter=voter;


voter.voterId=34;
voter.voterName="Ram";
voter.voterLocation= "Davangere";

politician.getDetails();
}



}