class Paper {

String brand;
String type;
String color;
double price;
int size;
int pages;
boolean recyclable;
String usage;
double weight;
int stock;

Paper(String brand,String type,String color,double price,int size,int pages,boolean recyclable,String usage,double weight,int stock){

this.brand = brand;
this.type = type;
this.color = color;
this.price = price;
this.size = size;
this.pages = pages;
this.recyclable = recyclable;
this.usage = usage;
this.weight = weight;
this.stock = stock;

}

void display(){

System.out.println(this.brand);
System.out.println(this.type);
System.out.println(this.color);
System.out.println(this.price);
System.out.println(this.size);
System.out.println(this.pages);
System.out.println(this.recyclable);
System.out.println(this.usage);
System.out.println(this.weight);
System.out.println(this.stock);

}

}