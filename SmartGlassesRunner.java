class SmartGlassesRunner{

public static void main(String[] args){

SmartGlasses s1 = new SmartGlasses("RayBan","Stories","OLED","Black","Bluetooth");

System.out.println("Brand: " + s1.brand);
System.out.println("Model: " + s1.model);
System.out.println("Display Type: " + s1.displayType);
System.out.println("Color: " + s1.color);
System.out.println("Connectivity: " + s1.connectivity);

SmartGlasses s2 = new SmartGlasses(10,32,1);

System.out.println("Battery Life: " + s2.batteryLife);
System.out.println("Storage: " + s2.storage);
System.out.println("Warranty: " + s2.warranty);

SmartGlasses s3 = new SmartGlasses(45000,0.15);

System.out.println("Price: " + s3.price);
System.out.println("Weight: " + s3.weight);

SmartGlasses s4 = new SmartGlasses(true,true);

System.out.println("Camera: " + s4.camera);
System.out.println("Voice Control: " + s4.voiceControl);

}
}