class Trophy{

String name;
String material;
String color;
double height;
double weight;
double price;
String event;
String brand;
String shape;
int year;

Trophy(String name,String material,String color,double height,double weight,double price,String event,String brand,String shape,int year){

this.name=name;
this.material=material;
this.color=color;
this.height=height;
this.weight=weight;
this.price=price;
this.event=event;
this.brand=brand;
this.shape=shape;
this.year=year;

}

void display(){

System.out.println("Trophy name is : "+this.name);
System.out.println("Material used is : "+this.material);
System.out.println("Color is : "+this.color);
System.out.println("Height is : "+this.height);
System.out.println("Weight is : "+this.weight);
System.out.println("Price is : "+this.price);
System.out.println("Event name is : "+this.event);
System.out.println("Brand is : "+this.brand);
System.out.println("Shape is : "+this.shape);
System.out.println("Year of award is : "+this.year);

}

}