class ElectricScooterRunner{

public static void main(String[] args){

ElectricScooter e1 = new ElectricScooter("Ola","S1Pro","Red","HubMotor","LithiumIon");

System.out.println("Brand: "+e1.brand);
System.out.println("Model: "+e1.model);
System.out.println("Color: "+e1.color);
System.out.println("Motor Type: "+e1.motorType);
System.out.println("Battery Type: "+e1.batteryType);

ElectricScooter e2 = new ElectricScooter(150,6,3);

System.out.println("Range: "+e2.range);
System.out.println("Charging Time: "+e2.chargingTime);
System.out.println("Warranty: "+e2.warranty);

ElectricScooter e3 = new ElectricScooter(120000,120);

System.out.println("Price: "+e3.price);
System.out.println("Weight: "+e3.weight);

ElectricScooter e4 = new ElectricScooter(true,true);

System.out.println("Bluetooth: "+e4.bluetooth);
System.out.println("GPS: "+e4.gps);

}
}