class BioPrinterRunner{

public static void main(String[] args){

BioPrinter b1=new BioPrinter("Cellink","BIOX","Inkjet","BioInk","TissuePrinting");

System.out.println("Brand: "+b1.brand);
System.out.println("Model: "+b1.model);
System.out.println("Technology: "+b1.printingTech);
System.out.println("Material Type: "+b1.materialType);
System.out.println("Application: "+b1.application);

BioPrinter b2=new BioPrinter(50,20,3);

System.out.println("Resolution: "+b2.resolution);
System.out.println("Speed: "+b2.speed);
System.out.println("Warranty: "+b2.warranty);

BioPrinter b3=new BioPrinter(750000,150.5);

System.out.println("Price: "+b3.price);
System.out.println("Weight: "+b3.weight);

BioPrinter b4=new BioPrinter(true,true);

System.out.println("Sterile: "+b4.sterile);
System.out.println("AI Assisted: "+b4.aiAssisted);

}
}