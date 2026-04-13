class Prision{

int prisionId;

Criminal criminal= new Criminal();


Prision(){
}
Prision(int prisionId, Criminal criminal){
this.criminal=criminal;
this.prisionId=prisionId;

}

public boolean saveCriminal(int prisionId, Criminal criminal){

boolean isCriminalSaved=false;
boolean isCriminalIdValid=false;
boolean isCriminalNameValid=false;
boolean isCriminalLocationValid=false;

this.criminal=criminal;

if(criminal.criminalId>0){
isCriminalIdValid=true;
}
if(criminal.criminalName!=null&&!criminal.criminalName.isEmpty()){
isCriminalNameValid=true;
}
if(criminal.criminalLocation!=null&&!criminal.criminalLocation.isEmpty()){
isCriminalLocationValid=true;
}
isCriminalSaved=true;
return isCriminalSaved;

}


public void getDetails(){

System.out.println("Criminal id : "+this.criminal.criminalId);
System.out.println("Criminal name : "+this.criminal.criminalName);
System.out.println("Criminal location: "+this.criminal.criminalLocation);
}
}