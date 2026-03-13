class GamingConsoleRunner{

public static void main(String[] args){

GamingConsole g1 = new GamingConsole("Sony","PS5","White","AMD","OrbisOS");

System.out.println("Brand: "+g1.brand);
System.out.println("Model: "+g1.model);
System.out.println("Color: "+g1.color);
System.out.println("Processor: "+g1.processor);
System.out.println("OS: "+g1.os);

GamingConsole g2 = new GamingConsole(1024,2,2);

System.out.println("Storage: "+g2.storage);
System.out.println("Controllers: "+g2.controllers);
System.out.println("Warranty: "+g2.warranty);

GamingConsole g3 = new GamingConsole(55000,4.5);

System.out.println("Price: "+g3.price);
System.out.println("Weight: "+g3.weight);

GamingConsole g4 = new GamingConsole(true,true);

System.out.println("VR Support: "+g4.vrSupport);
System.out.println("WiFi: "+g4.wifi);

}
}