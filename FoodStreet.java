class FoodStreet{

int foodStreetId;
Stall stall= new Stall();

FoodStreet(){

}
FoodStreet(int foodStreetId, Stall stall){

this.foodStreetId=foodStreetId;
this.stall=stall;
}
public boolean saveStall(int foodStreetId,Stall stall){

boolean isStallSaved=false;
boolean isStallIdValid=false;
boolean isStallNameValid=false;
boolean isStallLocationValid=false;

this.stall=stall;

if(stall.stallId>0){
isStallIdValid=true;

}

if(stall.stallName!=null&&!stall.stallName.isEmpty()){
isStallNameValid=true;
}

if(stall.stallLocation!=null&&!stall.stallLocation.isEmpty()){
isStallLocationValid=true;
}
isStallSaved=true;
return isStallSaved;
}

public void getDetails(){


System.out.println("Stall Id : "+this.stall.stallId);
System.out.println("Stall name  :"+this.stall.stallName);
System.out.println("Stall location:  "+this.stall.stallLocation);

}







}