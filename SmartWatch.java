class SmartWatch{

String brand;
String model;
String color;
String os;
String displayType;
int batteryLife;
int storage;
int warranty;
double price;
double weight;
boolean waterproof;
boolean bluetooth;

SmartWatch(String brand,String model,String color,String os,String displayType){
this.brand=brand;
this.model=model;
this.color=color;
this.os=os;
this.displayType=displayType;
}

SmartWatch(int batteryLife,int storage,int warranty){
this.batteryLife=batteryLife;
this.storage=storage;
this.warranty=warranty;
}

SmartWatch(double price,double weight){
this.price=price;
this.weight=weight;
}

SmartWatch(boolean waterproof,boolean bluetooth){
this.waterproof=waterproof;
this.bluetooth=bluetooth;
}

}