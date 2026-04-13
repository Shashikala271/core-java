class MapConstructorRunner{
public static void main(String[] info){


Location location= new Location();

Map map=new Map(12,location);


location.locationId=2;
location.locationName="Benglur";
location.areaName="Rajajinagar";

map.getDetails();


}


}