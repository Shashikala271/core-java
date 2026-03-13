class TelescopeRunner{

public static void main(String[] args){

Telescope t1 = new Telescope("JamesWebb","NASA","SegmentedMirror","Space","Infrared");

System.out.println("Name: " + t1.name);
System.out.println("Observatory: " + t1.observatory);
System.out.println("Mirror Type: " + t1.mirrorType);
System.out.println("Location: " + t1.location);
System.out.println("Wavelength: " + t1.wavelength);

Telescope t2 = new Telescope(6,2021,5);

System.out.println("Diameter: " + t2.diameter);
System.out.println("Launch Year: " + t2.launchYear);
System.out.println("Warranty: " + t2.warranty);

Telescope t3 = new Telescope(10000000000.0,6500);

System.out.println("Cost: " + t3.cost);
System.out.println("Weight: " + t3.weight);

Telescope t4 = new Telescope(true,true);

System.out.println("Space Based: " + t4.spaceBased);
System.out.println("Active: " + t4.active);

}
}