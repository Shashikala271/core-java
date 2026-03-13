class ThreeDPrinterRunner{

public static void main(String[] args){

ThreeDPrinter p1 = new ThreeDPrinter("Creality","Ender3","FDM","PLA","WiFi");

System.out.println("Brand: " + p1.brand);
System.out.println("Model: " + p1.model);
System.out.println("Printing Technology: " + p1.printingTech);
System.out.println("Material Type: " + p1.materialType);
System.out.println("Connectivity: " + p1.connectivity);

ThreeDPrinter p2 = new ThreeDPrinter(220,260,2);

System.out.println("Build Volume: " + p2.buildVolume);
System.out.println("Nozzle Temperature: " + p2.nozzleTemp);
System.out.println("Warranty: " + p2.warranty);

ThreeDPrinter p3 = new ThreeDPrinter(35000,12.5);

System.out.println("Price: " + p3.price);
System.out.println("Weight: " + p3.weight);

ThreeDPrinter p4 = new ThreeDPrinter(true,true);

System.out.println("Auto Level: " + p4.autoLevel);
System.out.println("WiFi: " + p4.wifi);

}
}