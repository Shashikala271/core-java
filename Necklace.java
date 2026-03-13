class Necklace{

String brand;
String material;
String color;
String design;
String stoneType;
int length;
int stoneCount;
int warranty;
double price;
double weight;
boolean gold;
boolean adjustable;

Necklace(String brand,String material,String color,String design,String stoneType){
this.brand=brand;
this.material=material;
this.color=color;
this.design=design;
this.stoneType=stoneType;
}

Necklace(int length,int stoneCount,int warranty){
this.length=length;
this.stoneCount=stoneCount;
this.warranty=warranty;
}

Necklace(double price,double weight){
this.price=price;
this.weight=weight;
}

Necklace(boolean gold,boolean adjustable){
this.gold=gold;
this.adjustable=adjustable;
}

}