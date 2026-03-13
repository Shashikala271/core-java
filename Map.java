class Map{

String name;
String country;
String type;
double scale;
String publisher;
int year;
boolean digital;
String language;
double price;
int stock;

Map(String name,String country,String type,double scale,String publisher,int year,boolean digital,String language,double price,int stock){

this.name=name;
this.country=country;
this.type=type;
this.scale=scale;
this.publisher=publisher;
this.year=year;
this.digital=digital;
this.language=language;
this.price=price;
this.stock=stock;

}

void display(){

System.out.println(this.name);
System.out.println(this.country);
System.out.println(this.type);
System.out.println(this.scale);
System.out.println(this.publisher);
System.out.println(this.year);
System.out.println(this.digital);
System.out.println(this.language);
System.out.println(this.price);
System.out.println(this.stock);

}

}