class BioPrinter{

String brand;
String model;
String printingTech;
String materialType;
String application;
int resolution;
int speed;
int warranty;
double price;
double weight;
boolean sterile;
boolean aiAssisted;

BioPrinter(String brand,String model,String printingTech,String materialType,String application){
this.brand=brand;
this.model=model;
this.printingTech=printingTech;
this.materialType=materialType;
this.application=application;
}

BioPrinter(int resolution,int speed,int warranty){
this.resolution=resolution;
this.speed=speed;
this.warranty=warranty;
}

BioPrinter(double price,double weight){
this.price=price;
this.weight=weight;
}

BioPrinter(boolean sterile,boolean aiAssisted){
this.sterile=sterile;
this.aiAssisted=aiAssisted;
}

}