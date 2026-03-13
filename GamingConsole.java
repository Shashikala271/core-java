class GamingConsole{

String brand;
String model;
String color;
String processor;
String os;
int storage;
int controllers;
int warranty;
double price;
double weight;
boolean vrSupport;
boolean wifi;

GamingConsole(String brand,String model,String color,String processor,String os){
this.brand=brand;
this.model=model;
this.color=color;
this.processor=processor;
this.os=os;
}

GamingConsole(int storage,int controllers,int warranty){
this.storage=storage;
this.controllers=controllers;
this.warranty=warranty;
}

GamingConsole(double price,double weight){
this.price=price;
this.weight=weight;
}

GamingConsole(boolean vrSupport,boolean wifi){
this.vrSupport=vrSupport;
this.wifi=wifi;
}

}