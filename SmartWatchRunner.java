class SmartWatchRunner{

public static void main(String[] args){

SmartWatch s1 = new SmartWatch("Apple","Series 9","Black","WatchOS","OLED");

System.out.println("Brand: "+s1.brand);
System.out.println("Model: "+s1.model);
System.out.println("Color: "+s1.color);
System.out.println("OS: "+s1.os);
System.out.println("Display: "+s1.displayType);

SmartWatch s2 = new SmartWatch(36,32,1);

System.out.println("Battery Life: "+s2.batteryLife);
System.out.println("Storage: "+s2.storage);
System.out.println("Warranty: "+s2.warranty);

SmartWatch s3 = new SmartWatch(45000,0.4);

System.out.println("Price: "+s3.price);
System.out.println("Weight: "+s3.weight);

SmartWatch s4 = new SmartWatch(true,true);

System.out.println("Waterproof: "+s4.waterproof);
System.out.println("Bluetooth: "+s4.bluetooth);

}
}