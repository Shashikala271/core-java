class HeadphonesRunner{

public static void main(String[] args){

Headphones h1 = new Headphones("Sony","WH1000XM5","Black","OverEar","Bluetooth");

System.out.println("Brand: "+h1.brand);
System.out.println("Model: "+h1.model);
System.out.println("Color: "+h1.color);
System.out.println("Type: "+h1.type);
System.out.println("Connectivity: "+h1.connectivity);

Headphones h2 = new Headphones(30,40,1);

System.out.println("Battery Life: "+h2.batteryLife);
System.out.println("Drivers: "+h2.drivers);
System.out.println("Warranty: "+h2.warranty);

Headphones h3 = new Headphones(30000,0.25);

System.out.println("Price: "+h3.price);
System.out.println("Weight: "+h3.weight);

Headphones h4 = new Headphones(true,true);

System.out.println("Noise Cancellation: "+h4.noiseCancellation);
System.out.println("Microphone: "+h4.microphone);

}
}