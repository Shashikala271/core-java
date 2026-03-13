class Stand{

String type;
String material;
String color;
double height;
double weight;
double price;
String brand;
boolean adjustable;
String usage;
int stock;

Stand(String type,String material,String color,double height,double weight,double price,String brand,boolean adjustable,String usage,int stock){

this.type=type;
this.material=material;
this.color=color;
this.height=height;
this.weight=weight;
this.price=price;
this.brand=brand;
this.adjustable=adjustable;
this.usage=usage;
this.stock=stock;

}

void display(){

System.out.println("Stand type is : " + this.type);
System.out.println("Material used is : " + this.material);
System.out.println("Color of stand is : " + this.color);
System.out.println("Height of stand is : " + this.height);
System.out.println("Weight of stand is : " + this.weight);
System.out.println("Price of stand is : " + this.price);
System.out.println("Brand of stand is : " + this.brand);
System.out.println("Adjustable feature is : " + this.adjustable);
System.out.println("Usage of stand is : " + this.usage);
System.out.println("Stock available is : " + this.stock);

}

}