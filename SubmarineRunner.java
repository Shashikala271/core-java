class SubmarineRunner{

public static void main(String[] args){

Submarine s1=new Submarine("Arihant","India","Ballistic","Nuclear","Defense");

System.out.println("Name: "+s1.name);
System.out.println("Country: "+s1.country);
System.out.println("Type: "+s1.type);
System.out.println("Propulsion: "+s1.propulsion);
System.out.println("Mission: "+s1.mission);

Submarine s2=new Submarine(95,12,5);

System.out.println("Crew: "+s2.crew);
System.out.println("Torpedoes: "+s2.torpedoes);
System.out.println("Warranty: "+s2.warranty);

Submarine s3=new Submarine(112.0,6000.0);

System.out.println("Length: "+s3.length);
System.out.println("Weight: "+s3.weight);

Submarine s4=new Submarine(true,true);

System.out.println("Nuclear Powered: "+s4.nuclearPowered);
System.out.println("Stealth: "+s4.stealth);

}
}