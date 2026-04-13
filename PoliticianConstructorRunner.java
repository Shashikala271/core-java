class PoliticianConstructorRunner{

public static void main(String[] politi){

Voter voter= new Voter();

Politician politician = new Politician(45,voter);




voter.voterId=34;
voter.voterName="Ram";
voter.voterLocation= "Davangere";

politician.getDetails();
}



}