class WindTurbineRunner{

public static void main(String[] args){

WindTurbine w1=new WindTurbine("GE","Haliade-X","NorthSea","CarbonFiber","AIControl");

System.out.println("Brand: "+w1.brand);
System.out.println("Model: "+w1.model);
System.out.println("Location: "+w1.location);
System.out.println("Blade Material: "+w1.bladeMaterial);
System.out.println("Control System: "+w1.controlSystem);

WindTurbine w2=new WindTurbine(107,14000,5);

System.out.println("Blade Length: "+w2.bladeLength);
System.out.println("Capacity: "+w2.capacity);
System.out.println("Warranty: "+w2.warranty);

WindTurbine w3=new WindTurbine(260.0,12000000.0);

System.out.println("Height: "+w3.height);
System.out.println("Cost: "+w3.cost);

WindTurbine w4=new WindTurbine(true,true);

System.out.println("Offshore: "+w4.offshore);
System.out.println("Smart Monitoring: "+w4.smartMonitoring);

}
}