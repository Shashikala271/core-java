class WindTurbine{

String brand;
String model;
String location;
String bladeMaterial;
String controlSystem;
int bladeLength;
int capacity;
int warranty;
double height;
double cost;
boolean offshore;
boolean smartMonitoring;

WindTurbine(String brand,String model,String location,String bladeMaterial,String controlSystem){
this.brand=brand;
this.model=model;
this.location=location;
this.bladeMaterial=bladeMaterial;
this.controlSystem=controlSystem;
}

WindTurbine(int bladeLength,int capacity,int warranty){
this.bladeLength=bladeLength;
this.capacity=capacity;
this.warranty=warranty;
}

WindTurbine(double height,double cost){
this.height=height;
this.cost=cost;
}

WindTurbine(boolean offshore,boolean smartMonitoring){
this.offshore=offshore;
this.smartMonitoring=smartMonitoring;
}

}