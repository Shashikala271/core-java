class DumbBell{

String brand;
String material;
String color;
double weight;
double price;
String shape;
boolean adjustable;
String usage;
String manufacturer;
int stock;

DumbBell(String brand,String material,String color,double weight,double price,String shape,boolean adjustable,String usage,String manufacturer,int stock){

this.brand=brand;
this.material=material;
this.color=color;
this.weight=weight;
this.price=price;
this.shape=shape;
this.adjustable=adjustable;
this.usage=usage;
this.manufacturer=manufacturer;
this.stock=stock;

}

void display(){

System.out.println("Brand is : "+this.brand);
System.out.println("Material is : "+this.material);
System.out.println("Color is : "+this.color);
System.out.println("Weight is : "+this.weight);
System.out.println("Price is : "+this.price);
System.out.println("Shape is : "+this.shape);
System.out.println("Adjustable : "+this.adjustable);
System.out.println("Usage is : "+this.usage);
System.out.println("Manufacturer is : "+this.manufacturer);
System.out.println("Stock available : "+this.stock);

}

}