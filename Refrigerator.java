class Refrigerator{

String brand;
String model;
String color;
String coolingType;
String energyRating;
int capacity;
int shelves;
int warranty;
double price;
double weight;
boolean inverter;
boolean frostFree;

Refrigerator(String brand,String model,String color,String coolingType,String energyRating){
this.brand=brand;
this.model=model;
this.color=color;
this.coolingType=coolingType;
this.energyRating=energyRating;
}

Refrigerator(int capacity,int shelves,int warranty){
this.capacity=capacity;
this.shelves=shelves;
this.warranty=warranty;
}

Refrigerator(double price,double weight){
this.price=price;
this.weight=weight;
}

Refrigerator(boolean inverter,boolean frostFree){
this.inverter=inverter;
this.frostFree=frostFree;
}

}