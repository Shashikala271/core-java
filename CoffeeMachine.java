class CoffeeMachine{

String brand;
String model;
String color;
String type;
String powerSource;
int capacity;
int temperatureLevels;
int warranty;
double price;
double weight;
boolean autoClean;
boolean milkFrother;

CoffeeMachine(String brand,String model,String color,String type,String powerSource){
this.brand=brand;
this.model=model;
this.color=color;
this.type=type;
this.powerSource=powerSource;
}

CoffeeMachine(int capacity,int temperatureLevels,int warranty){
this.capacity=capacity;
this.temperatureLevels=temperatureLevels;
this.warranty=warranty;
}

CoffeeMachine(double price,double weight){
this.price=price;
this.weight=weight;
}

CoffeeMachine(boolean autoClean,boolean milkFrother){
this.autoClean=autoClean;
this.milkFrother=milkFrother;
}

}