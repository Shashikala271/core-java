class Pepper {

String type;
String color;
String origin;
double weight;
double price;
boolean organic;
String brand;
String taste;
int shelfLife;
int stock;

Pepper(String type,String color,String origin,double weight,double price,boolean organic,String brand,String taste,int shelfLife,int stock){

this.type = type;
this.color = color;
this.origin = origin;
this.weight = weight;
this.price = price;
this.organic = organic;
this.brand = brand;
this.taste = taste;
this.shelfLife = shelfLife;
this.stock = stock;

}

void display(){

System.out.println(this.type);
System.out.println(this.color);
System.out.println(this.origin);
System.out.println(this.weight);
System.out.println(this.price);
System.out.println(this.organic);
System.out.println(this.brand);
System.out.println(this.taste);
System.out.println(this.shelfLife);
System.out.println(this.stock);

}

}