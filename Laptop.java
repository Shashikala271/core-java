class Laptop{
String brand;
String processor;
int ram;
int storage;
double price;
String color;
double weight;
String os;
boolean touchScreen;
int warranty;
String graphics;
boolean keyboardlight;

Laptop(String brand,String processor,String color,String os,String graphics){

this.brand=brand;
this.processor=processor;
this.color=color;
this.os=os;
this.graphics=graphics;
}

Laptop(int ram,int storage,int warranty){
this.ram=ram;
this.storage=storage;
this.warranty=warranty;
}





Laptop(double weight,double price){
this.weight=weight;
this.price=price;
}


Laptop(boolean touchScreen,boolean keyboardlight){
this.touchScreen=touchScreen;
this.keyboardlight=keyboardlight;
}



}