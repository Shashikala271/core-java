class LaptopRunner{
public static void main(String[] lapinfo){

Laptop l1=new Laptop("Lenvo","intel i5","Black","Windows","Integrated");
System.out.println("Laptop brand name is: "+l1.brand);
System.out.println("Laptop processor is :"+l1.processor);
System.out.println("laptop color : "+l1.color);
System.out.println("Laptop os : "+l1.os);
System.out.println("Laptop graphics: "+l1.graphics);

Laptop l2 =new Laptop(8,16,4);
System.out.println("RAM of laptop: "+l2.ram);
System.out.println("Laptop storage: "+l2.storage);
System.out.println("Laptop warranty: "+l2.warranty);

Laptop l3 =new Laptop(true,true);
System.out.println("Is laptop touchscreen: "+l3.touchScreen);
System.out.println("Is laptop keyboard has light: "+l3.keyboardlight);

}

}