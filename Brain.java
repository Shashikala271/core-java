class Brain{

String name;
double weight;
String color;
int neurons;
String function;
String species;
boolean healthy;
String doctor;
double iq;
int age;

Brain(String name,double weight,String color,int neurons,String function,String species,boolean healthy,String doctor,double iq,int age){

this.name=name;
this.weight=weight;
this.color=color;
this.neurons=neurons;
this.function=function;
this.species=species;
this.healthy=healthy;
this.doctor=doctor;
this.iq=iq;
this.age=age;

}

void display(){

System.out.println("Brain name is : "+this.name);
System.out.println("Weight of brain is : "+this.weight);
System.out.println("Color is : "+this.color);
System.out.println("Number of neurons : "+this.neurons);
System.out.println("Function is : "+this.function);
System.out.println("Species is : "+this.species);
System.out.println("Brain healthy : "+this.healthy);
System.out.println("Doctor name is : "+this.doctor);
System.out.println("IQ level is : "+this.iq);
System.out.println("Age is : "+this.age);

}

}