class SpaceStationRunner{

public static void main(String[] args){

SpaceStation s1=new SpaceStation("ISS","NASA","LowEarthOrbit","Space","Research");

System.out.println("Name: "+s1.name);
System.out.println("Agency: "+s1.agency);
System.out.println("Orbit: "+s1.orbitType);
System.out.println("Location: "+s1.location);
System.out.println("Purpose: "+s1.purpose);

SpaceStation s2=new SpaceStation(16,7,1998);

System.out.println("Modules: "+s2.modules);
System.out.println("Crew Capacity: "+s2.crewCapacity);
System.out.println("Launch Year: "+s2.launchYear);

SpaceStation s3=new SpaceStation(420000,150000000000.0);

System.out.println("Weight: "+s3.weight);
System.out.println("Cost: "+s3.cost);

SpaceStation s4=new SpaceStation(true,true);

System.out.println("Operational: "+s4.operational);
System.out.println("International: "+s4.international);

}
}