class Toxic{

String chemicalName;
String type;
String color;
double toxicityLevel;
String smell;
String origin;
boolean hazardous;
String manufacturer;
double quantity;
int stock;

Toxic(String chemicalName,String type,String color,double toxicityLevel,String smell,String origin,boolean hazardous,String manufacturer,double quantity,int stock){

this.chemicalName=chemicalName;
this.type=type;
this.color=color;
this.toxicityLevel=toxicityLevel;
this.smell=smell;
this.origin=origin;
this.hazardous=hazardous;
this.manufacturer=manufacturer;
this.quantity=quantity;
this.stock=stock;

}

void display(){

System.out.println("Chemical name is : "+this.chemicalName);
System.out.println("Type of chemical is : "+this.type);
System.out.println("Color is : "+this.color);
System.out.println("Toxicity level is : "+this.toxicityLevel);
System.out.println("Smell is : "+this.smell);
System.out.println("Origin is : "+this.origin);
System.out.println("Hazardous chemical : "+this.hazardous);
System.out.println("Manufacturer is : "+this.manufacturer);
System.out.println("Quantity available : "+this.quantity);
System.out.println("Stock available : "+this.stock);

}

}