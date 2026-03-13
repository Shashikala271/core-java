class Headphones{

String brand;
String model;
String color;
String type;
String connectivity;
int batteryLife;
int drivers;
int warranty;
double price;
double weight;
boolean noiseCancellation;
boolean microphone;

Headphones(String brand,String model,String color,String type,String connectivity){
this.brand=brand;
this.model=model;
this.color=color;
this.type=type;
this.connectivity=connectivity;
}

Headphones(int batteryLife,int drivers,int warranty){
this.batteryLife=batteryLife;
this.drivers=drivers;
this.warranty=warranty;
}

Headphones(double price,double weight){
this.price=price;
this.weight=weight;
}

Headphones(boolean noiseCancellation,boolean microphone){
this.noiseCancellation=noiseCancellation;
this.microphone=microphone;
}

}