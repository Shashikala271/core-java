class ThreeDPrinter{

String brand;
String model;
String printingTech;
String materialType;
String connectivity;
int buildVolume;
int nozzleTemp;
int warranty;
double price;
double weight;
boolean autoLevel;
boolean wifi;

ThreeDPrinter(String brand,String model,String printingTech,String materialType,String connectivity){
this.brand=brand;
this.model=model;
this.printingTech=printingTech;
this.materialType=materialType;
this.connectivity=connectivity;
}

ThreeDPrinter(int buildVolume,int nozzleTemp,int warranty){
this.buildVolume=buildVolume;
this.nozzleTemp=nozzleTemp;
this.warranty=warranty;
}

ThreeDPrinter(double price,double weight){
this.price=price;
this.weight=weight;
}

ThreeDPrinter(boolean autoLevel,boolean wifi){
this.autoLevel=autoLevel;
this.wifi=wifi;
}

}