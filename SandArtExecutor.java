class SandArtExecutor{

public static void main(String[] sand){

int price=SandArt.getPrice();
System.out.println(price); 
String  manufacture=SandArt.getManufacturer();
System.out.println(manufacture);
String country=SandArt.getCountryOrigin();
System.out.println(country);                                           
String aSIN=SandArt.aSIN();
System.out.println(aSIN); 
String packer=SandArt.packer();
System.out.println(packer); 
int itemWeight=SandArt.itemWeight();
System.out.println(itemWeight); 
int netQuantity=SandArt.netQuantity();
System.out.println(netQuantity); 
String genericName=SandArt.genericName();
System.out.println(genericName);

}

}