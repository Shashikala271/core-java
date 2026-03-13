class Shampoo{

String brand;
String type;
String fragrance;
double price;
int volume;
String hairType;
boolean herbal;
String color;
String manufacturer;
int stock;

Shampoo(String brand,String type,String fragrance,double price,int volume,String hairType,boolean herbal,String color,String manufacturer,int stock){

this.brand=brand;
this.type=type;
this.fragrance=fragrance;
this.price=price;
this.volume=volume;
this.hairType=hairType;
this.herbal=herbal;
this.color=color;
this.manufacturer=manufacturer;
this.stock=stock;

}

void display(){

System.out.println("Shampoo brand is : " + this.brand);
System.out.println("Type of shampoo is : " + this.type);
System.out.println("Fragrance is : " + this.fragrance);
System.out.println("Price of shampoo is : " + this.price);
System.out.println("Volume is : " + this.volume);
System.out.println("Suitable hair type is : " + this.hairType);
System.out.println("Herbal shampoo : " + this.herbal);
System.out.println("Color of shampoo is : " + this.color);
System.out.println("Manufacturer is : " + this.manufacturer);
System.out.println("Stock available is : " + this.stock);

}

}