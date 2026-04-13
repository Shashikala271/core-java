class IceCream{

int iceCreamId;
Flavour flavour= new Flavour();

IceCream(){}

IceCream(int iceCreamId, Flavour flavour){
this.iceCreamId=iceCreamId;
this.flavour=flavour;

}

public boolean saveFlavour(int iceCreamId,Flavour flavour){

boolean isFlavourSaved=false;
boolean isFlavourIdValid=false;
boolean isFlavourNameValid=false;
boolean isFlavourAvaliableValid=false;

this.flavour=flavour;

if(flavour.flavourId>0){
isFlavourIdValid=true;

}

if(flavour.flavourName!=null&&flavour.flavourName.isEmpty()){
isFlavourNameValid=true;
}

if(flavour.flavourAvailable!=null&&flavour.flavourAvailable.isEmpty()){
isFlavourAvaliableValid=true;

}

isFlavourSaved=true;
return isFlavourSaved;

}

public  void getDetails(){

System.out.println("flavour ID :"+this.flavour.flavourId);
System.out.println("Flavour name : "+this.flavour.flavourName);
System.out.println("Flavour avaliable: "+this.flavour.flavourAvailable);
}
}