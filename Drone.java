class Drone{

String brand;
String model;
String color;
String cameraType;
String controlType;
int flightTime;
int range;
int warranty;
double price;
double weight;
boolean gps;
boolean obstacleSensor;

Drone(String brand,String model,String color,String cameraType,String controlType){
this.brand=brand;
this.model=model;
this.color=color;
this.cameraType=cameraType;
this.controlType=controlType;
}

Drone(int flightTime,int range,int warranty){
this.flightTime=flightTime;
this.range=range;
this.warranty=warranty;
}

Drone(double price,double weight){
this.price=price;
this.weight=weight;
}

Drone(boolean gps,boolean obstacleSensor){
this.gps=gps;
this.obstacleSensor=obstacleSensor;
}

}