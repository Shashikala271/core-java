class PoliticianMethodRunner{

public static void main(String[] politi){

Voter voter= new Voter();

Politician politician = new Politician();


politician.saveVoter(45,voter);

voter.voterId=34;
voter.voterName="Ram";
voter.voterLocation= "Davangere";

politician.getDetails();
}



}