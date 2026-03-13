class Organizer{

String brand;
String material;
String color;
double price;
int compartments;
String usage;
String manufacturer;
double weight;
boolean portable;
int stock;

Organizer(String brand,String material,String color,double price,int compartments,String usage,String manufacturer,double weight,boolean portable,int stock){

this.brand=brand;
this.material=material;
this.color=color;
this.price=price;
this.compartments=compartments;
this.usage=usage;
this.manufacturer=manufacturer;
this.weight=weight;
this.portable=portable;
this.stock=stock;

}

void display(){

System.out.println("Organizer brand is : "+this.brand);
System.out.println("Material is : "+this.material);
System.out.println("Color is : "+this.color);
System.out.println("Price is : "+this.price);
System.out.println("Compartments are : "+this.compartments);
System.out.println("Usage is : "+this.usage);
System.out.println("Manufacturer is : "+this.manufacturer);
System.out.println("Weight is : "+this.weight);
System.out.println("Portable : "+this.portable);
System.out.println("Stock available : "+this.stock);

}

}