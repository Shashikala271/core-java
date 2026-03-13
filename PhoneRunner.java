class PhoneRunner{

public static void main(String[] args){

Phone p1=new Phone("Samsung","S23","Black","Android","Snapdragon");

System.out.println("Phone brand: "+p1.brand);
System.out.println("Phone model: "+p1.model);
System.out.println("Phone color: "+p1.color);
System.out.println("Phone OS: "+p1.os);
System.out.println("Phone processor: "+p1.processor);

Phone p2=new Phone(8,256,5000);

System.out.println("Phone RAM: "+p2.ram);
System.out.println("Phone storage: "+p2.storage);
System.out.println("Battery: "+p2.battery);

Phone p3=new Phone(75000,6.7);

System.out.println("Phone price: "+p3.price);
System.out.println("Screen size: "+p3.screenSize);

Phone p4=new Phone(true,true);

System.out.println("Fingerprint: "+p4.fingerprint);
System.out.println("Face unlock: "+p4.faceUnlock);

}

}