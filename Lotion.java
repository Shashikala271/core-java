class Lotion{

String brand;
String fragrance;
String skinType;
double price;
int volume;
String color;
boolean herbal;
String manufacturer;
String usage;
int stock;

Lotion(String brand,String fragrance,String skinType,double price,int volume,String color,boolean herbal,String manufacturer,String usage,int stock){

this.brand=brand;
this.fragrance=fragrance;
this.skinType=skinType;
this.price=price;
this.volume=volume;
this.color=color;
this.herbal=herbal;
this.manufacturer=manufacturer;
this.usage=usage;
this.stock=stock;

}

void display(){

System.out.println("Lotion brand is : "+this.brand);
System.out.println("Fragrance is : "+this.fragrance);
System.out.println("Skin type is : "+this.skinType);
System.out.println("Price is : "+this.price);
System.out.println("Volume is : "+this.volume);
System.out.println("Color is : "+this.color);
System.out.println("Herbal lotion : "+this.herbal);
System.out.println("Manufacturer is : "+this.manufacturer);
System.out.println("Usage is : "+this.usage);
System.out.println("Stock available : "+this.stock);

}

}