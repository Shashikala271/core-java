class SatelliteRunner{

public static void main(String[] args){

Satellite s1=new Satellite("INSAT","ISRO","GEO","Communication","GSLV");

System.out.println(s1.name);
System.out.println(s1.agency);
System.out.println(s1.orbitType);
System.out.println(s1.purpose);
System.out.println(s1.launchVehicle);

Satellite s2=new Satellite(2013,15,4);

System.out.println(s2.launchYear);
System.out.println(s2.missionDuration);
System.out.println(s2.solarPanels);

Satellite s3=new Satellite(3200,500);

System.out.println(s3.weight);
System.out.println(s3.cost);

Satellite s4=new Satellite(true,true);

System.out.println(s4.active);
System.out.println(s4.communication);

}
}