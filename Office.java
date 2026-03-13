class Office{

String name;
String location;
int employees;
String department;
double salary;
String manager;
boolean open;
String city;
double rating;
int year;

Office(String name,String location,int employees,String department,double salary,String manager,boolean open,String city,double rating,int year){

this.name=name;
this.location=location;
this.employees=employees;
this.department=department;
this.salary=salary;
this.manager=manager;
this.open=open;
this.city=city;
this.rating=rating;
this.year=year;

}

void display(){

System.out.println("Office name is : "+this.name);
System.out.println("Location is : "+this.location);
System.out.println("Number of employees : "+this.employees);
System.out.println("Department is : "+this.department);
System.out.println("Salary is : "+this.salary);
System.out.println("Manager name : "+this.manager);
System.out.println("Office open : "+this.open);
System.out.println("City is : "+this.city);
System.out.println("Rating is : "+this.rating);
System.out.println("Year established : "+this.year);

}

}