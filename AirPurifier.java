class AirPurifier{

String brand;
String model;
String filterType;
String color;
String controlType;
int coverageArea;
int fanSpeed;
int warranty;
double price;
double weight;
boolean wifi;
boolean airQualitySensor;

AirPurifier(String brand,String model,String filterType,String color,String controlType){
this.brand=brand;
this.model=model;
this.filterType=filterType;
this.color=color;
this.controlType=controlType;
}

AirPurifier(int coverageArea,int fanSpeed,int warranty){
this.coverageArea=coverageArea;
this.fanSpeed=fanSpeed;
this.warranty=warranty;
}

AirPurifier(double price,double weight){
this.price=price;
this.weight=weight;
}

AirPurifier(boolean wifi,boolean airQualitySensor){
this.wifi=wifi;
this.airQualitySensor=airQualitySensor;
}

}