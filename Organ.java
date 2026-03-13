class Organ{

String name;
String bodyPart;
String function;
double weight;
String color;
String system;
boolean vital;
String doctor;
int count;
int year;

Organ(String name,String bodyPart,String function,double weight,String color,String system,boolean vital,String doctor,int count,int year){

this.name=name;
this.bodyPart=bodyPart;
this.function=function;
this.weight=weight;
this.color=color;
this.system=system;
this.vital=vital;
this.doctor=doctor;
this.count=count;
this.year=year;

}

void display(){

System.out.println("Organ name is : "+this.name);
System.out.println("Body part is : "+this.bodyPart);
System.out.println("Function is : "+this.function);
System.out.println("Weight is : "+this.weight);
System.out.println("Color is : "+this.color);
System.out.println("Body system is : "+this.system);
System.out.println("Vital organ : "+this.vital);
System.out.println("Doctor name : "+this.doctor);
System.out.println("Count is : "+this.count);
System.out.println("Year recorded : "+this.year);

}

}