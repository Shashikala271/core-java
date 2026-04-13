class Map{


Location location=  new Location();
int mapId;

Map(){

System.out.println("Reference way of Instance Init");

}

Map(int mapId,Location location){

System.out.println("Constructor way of Instance Init....");
this.mapId=mapId;
this.location=location;
}

public boolean saveLocation(int mapId,Location location){
	this.location=location;
boolean isSaveLocationCreated=false;
boolean isLocationIdValid=false;
boolean isLocationNameValid=false;
boolean isAreaValid=false;

if(location.locationId>0){
isLocationIdValid=true;
}
if(location.locationName!=null&&!location.locationName.isEmpty()){

isLocationNameValid=true;

}
if(location.areaName!=null&&!location.areaName.isEmpty()){
isAreaValid=true;
}

isSaveLocationCreated=true;
return isSaveLocationCreated;
}


public void getDetails(){
	
	System.out.println("Location id : "+this.location.locationId);
	System.out.println("Location name : "+this.location.locationName);
	
	System.out.println("Area name : "+this.location.areaName);
	
}


}