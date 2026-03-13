class Garlic {

String variety;
String color;
String origin;
double weight;
double price;
boolean organic;
String taste;
int cloves;
int shelfLife;
int stock;

Garlic(String variety,String color,String origin,double weight,double price,boolean organic,String taste,int cloves,int shelfLife,int stock){

this.variety = variety;
this.color = color;
this.origin = origin;
this.weight = weight;
this.price = price;
this.organic = organic;
this.taste = taste;
this.cloves = cloves;
this.shelfLife = shelfLife;
this.stock = stock;

}

void display(){

System.out.println(this.variety);
System.out.println(this.color);
System.out.println(this.origin);
System.out.println(this.weight);
System.out.println(this.price);
System.out.println(this.organic);
System.out.println(this.taste);
System.out.println(this.cloves);
System.out.println(this.shelfLife);
System.out.println(this.stock);

}

}