class ElectricScooter{

String brand;
String model;
String color;
String motorType;
String batteryType;
int range;
int chargingTime;
int warranty;
double price;
double weight;
boolean bluetooth;
boolean gps;

ElectricScooter(String brand,String model,String color,String motorType,String batteryType){
this.brand=brand;
this.model=model;
this.color=color;
this.motorType=motorType;
this.batteryType=batteryType;
}

ElectricScooter(int range,int chargingTime,int warranty){
this.range=range;
this.chargingTime=chargingTime;
this.warranty=warranty;
}

ElectricScooter(double price,double weight){
this.price=price;
this.weight=weight;
}

ElectricScooter(boolean bluetooth,boolean gps){
this.bluetooth=bluetooth;
this.gps=gps;
}

}