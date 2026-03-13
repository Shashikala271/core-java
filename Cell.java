class Cell{

String type;
String organism;
String shape;
double size;
String function;
String color;
boolean nucleus;
String scientist;
int count;
int year;

Cell(String type,String organism,String shape,double size,String function,String color,boolean nucleus,String scientist,int count,int year){

this.type=type;
this.organism=organism;
this.shape=shape;
this.size=size;
this.function=function;
this.color=color;
this.nucleus=nucleus;
this.scientist=scientist;
this.count=count;
this.year=year;

}

void display(){

System.out.println("Cell type is : "+this.type);
System.out.println("Organism is : "+this.organism);
System.out.println("Shape is : "+this.shape);
System.out.println("Size is : "+this.size);
System.out.println("Function is : "+this.function);
System.out.println("Color is : "+this.color);
System.out.println("Nucleus present : "+this.nucleus);
System.out.println("Scientist name : "+this.scientist);
System.out.println("Cell count : "+this.count);
System.out.println("Year discovered : "+this.year);

}

}