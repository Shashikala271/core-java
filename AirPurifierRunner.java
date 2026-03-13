class AirPurifierRunner{

public static void main(String[] args){

AirPurifier a1 = new AirPurifier("Dyson","TP07","HEPA","White","Remote");

System.out.println("Brand: " + a1.brand);
System.out.println("Model: " + a1.model);
System.out.println("Filter Type: " + a1.filterType);
System.out.println("Color: " + a1.color);
System.out.println("Control Type: " + a1.controlType);

AirPurifier a2 = new AirPurifier(500,5,2);

System.out.println("Coverage Area: " + a2.coverageArea);
System.out.println("Fan Speed: " + a2.fanSpeed);
System.out.println("Warranty: " + a2.warranty);

AirPurifier a3 = new AirPurifier(15000,4.5);

System.out.println("Price: " + a3.price);
System.out.println("Weight: " + a3.weight);

AirPurifier a4 = new AirPurifier(true,true);

System.out.println("WiFi Enabled: " + a4.wifi);
System.out.println("Air Quality Sensor: " + a4.airQualitySensor);

}
}