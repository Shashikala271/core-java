class SmartGlasses{

String brand;
String model;
String displayType;
String color;
String connectivity;
int batteryLife;
int storage;
int warranty;
double price;
double weight;
boolean camera;
boolean voiceControl;

SmartGlasses(String brand,String model,String displayType,String color,String connectivity){
this.brand=brand;
this.model=model;
this.displayType=displayType;
this.color=color;
this.connectivity=connectivity;
}

SmartGlasses(int batteryLife,int storage,int warranty){
this.batteryLife=batteryLife;
this.storage=storage;
this.warranty=warranty;
}

SmartGlasses(double price,double weight){
this.price=price;
this.weight=weight;
}

SmartGlasses(boolean camera,boolean voiceControl){
this.camera=camera;
this.voiceControl=voiceControl;
}

}