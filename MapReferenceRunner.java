class MapReferenceRunner{
public static void main(String[] info){

Map map=new Map();

Location location= new Location();


map.location=location;
location.locationId=2;
location.locationName="Benglur";
location.areaName="Rajajinagar";

map.getDetails();


}


}