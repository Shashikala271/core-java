class Politician{

int politicainId;
Voter voter= new Voter();

Politician(){
}
Politician(int politicainId, Voter voter){
this.politicainId=politicainId;
this.voter=voter;
}

public boolean saveVoter(int politicainId,Voter voter){

boolean isVoterSaved=false;
boolean isVoterIdValid=false;
boolean isVoterNameValid=false;
boolean isLocationValid=false;

this.voter=voter;


if(voter.voterId>0){
isVoterIdValid=true;
}
if(voter.voterName!=null&&!voter.voterName.isEmpty()){
 isVoterNameValid=true;
}
if(voter.voterLocation!=null&&!voter.voterLocation.isEmpty()){
isLocationValid=true;
}


isVoterSaved=true;
return isVoterSaved;
}

public void getDetails(){


System.out.println("Voter Id : "+this.voter.voterId);
System.out.println("Voter name: "+this.voter.voterName);
System.out.println("Voter location : "+this.voter.voterLocation);
}

}