class PVR{

String theaterName;
String location;
int screens;
int capacity;
double ticketPrice;
boolean imax;
String owner;
String city;
double rating;
int year;

PVR(String theaterName,String location,int screens,int capacity,double ticketPrice,boolean imax,String owner,String city,double rating,int year){

this.theaterName=theaterName;
this.location=location;
this.screens=screens;
this.capacity=capacity;
this.ticketPrice=ticketPrice;
this.imax=imax;
this.owner=owner;
this.city=city;
this.rating=rating;
this.year=year;

}

void display(){

System.out.println("Theater name is : "+this.theaterName);
System.out.println("Location is : "+this.location);
System.out.println("Number of screens : "+this.screens);
System.out.println("Capacity is : "+this.capacity);
System.out.println("Ticket price is : "+this.ticketPrice);
System.out.println("IMAX available : "+this.imax);
System.out.println("Owner is : "+this.owner);
System.out.println("City is : "+this.city);
System.out.println("Rating is : "+this.rating);
System.out.println("Established year : "+this.year);

}

}