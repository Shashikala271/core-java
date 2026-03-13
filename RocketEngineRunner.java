class RocketEngineRunner{

public static void main(String[] args){

RocketEngine r1=new RocketEngine("Raptor","SpaceX","Methane","FullFlow","Starship");

System.out.println("Name: "+r1.name);
System.out.println("Manufacturer: "+r1.manufacturer);
System.out.println("Fuel Type: "+r1.fuelType);
System.out.println("Cycle Type: "+r1.cycleType);
System.out.println("Rocket: "+r1.rocket);

RocketEngine r2=new RocketEngine(2300,1,3);

System.out.println("Thrust: "+r2.thrust);
System.out.println("Chambers: "+r2.chambers);
System.out.println("Warranty: "+r2.warranty);

RocketEngine r3=new RocketEngine(1600.0,2000000.0);

System.out.println("Weight: "+r3.weight);
System.out.println("Cost: "+r3.cost);

RocketEngine r4=new RocketEngine(true,true);

System.out.println("Reusable: "+r4.reusable);
System.out.println("Cryogenic: "+r4.cryogenic);

}
}