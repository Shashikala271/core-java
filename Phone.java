class Phone{

String brand;
String model;
String color;
String os;
String processor;
int ram;
int storage;
int battery;
double price;
double screenSize;
boolean fingerprint;
boolean faceUnlock;

Phone(String brand,String model,String color,String os,String processor){
this.brand=brand;
this.model=model;
this.color=color;
this.os=os;
this.processor=processor;
}

Phone(int ram,int storage,int battery){
this.ram=ram;
this.storage=storage;
this.battery=battery;
}

Phone(double price,double screenSize){
this.price=price;
this.screenSize=screenSize;
}

Phone(boolean fingerprint,boolean faceUnlock){
this.fingerprint=fingerprint;
this.faceUnlock=faceUnlock;
}

}