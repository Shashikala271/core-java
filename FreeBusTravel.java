class FreeBusTravel{

int busId;

Adhaar adhaar = new Adhaar();

FreeBusTravel(){}

FreeBusTravel(int busId,Adhaar adhaar){
this.busId=busId;
this.adhaar=adhaar;
}

public boolean createAdhaar(int busId,Adhaar adhaar){

boolean isAdhaarCreated=false;
boolean isAdhaarIdValid=false;
boolean isAdhaarNumberValid=false;
boolean isAdhaarNameValid=false;

this.adhaar=adhaar;

if(adhaar.adhaarId>0){
isAdhaarIdValid=true;
}
if(adhaar.adhaarNumber>0){
isAdhaarNumberValid=true;
}


if(adhaar.name!=null&&!adhaar.name.isEmpty()){
isAdhaarNameValid=true;
}

isAdhaarCreated=true;

return isAdhaarCreated;

}

public void getDetails(){
System.out.println("Adhaar Id :"+this.adhaar.adhaarId);
System.out.println("Adhaar number : "+this.adhaar.adhaarNumber);
System.out.println("Adhaar name : "+this.adhaar.name);

}
}