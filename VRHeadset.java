class VRHeadset{

String brand;
String model;
String color;
String displayType;
String compatibility;
int resolution;
int refreshRate;
int warranty;
double price;
double weight;
boolean handTracking;
boolean wireless;

VRHeadset(String brand,String model,String color,String displayType,String compatibility){
this.brand=brand;
this.model=model;
this.color=color;
this.displayType=displayType;
this.compatibility=compatibility;
}

VRHeadset(int resolution,int refreshRate,int warranty){
this.resolution=resolution;
this.refreshRate=refreshRate;
this.warranty=warranty;
}

VRHeadset(double price,double weight){
this.price=price;
this.weight=weight;
}

VRHeadset(boolean handTracking,boolean wireless){
this.handTracking=handTracking;
this.wireless=wireless;
}

}