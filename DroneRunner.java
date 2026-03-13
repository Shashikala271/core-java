class DroneRunner{

public static void main(String[] args){

Drone d1 = new Drone("DJI","Air 3","Grey","4K","Remote");

System.out.println("Brand: "+d1.brand);
System.out.println("Model: "+d1.model);
System.out.println("Color: "+d1.color);
System.out.println("Camera Type: "+d1.cameraType);
System.out.println("Control Type: "+d1.controlType);

Drone d2 = new Drone(45,10000,2);

System.out.println("Flight Time: "+d2.flightTime);
System.out.println("Range: "+d2.range);
System.out.println("Warranty: "+d2.warranty);

Drone d3 = new Drone(120000,1.2);

System.out.println("Price: "+d3.price);
System.out.println("Weight: "+d3.weight);

Drone d4 = new Drone(true,true);

System.out.println("GPS: "+d4.gps);
System.out.println("Obstacle Sensor: "+d4.obstacleSensor);

}
}