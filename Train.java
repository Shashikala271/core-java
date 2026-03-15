class Train{

int trainId;
String trainName;
String sourceStation;
String destinationStation;
String trainType;
int totalSeats;
String departureTime;
String arrivalTime;
int travelDuration;
double ticketPrice;
boolean isRunning;
boolean hasAC;
boolean hasSleeper;
String operatingZone;
int totalStops;
String trainStatus;
int totalEnginePower;
String routeMap;
String managerName;
Boggy boggy;


public void getTrainDetails(){

System.out.println("--------------");
System.out.println("The Train details: ");
System.out.println("The Train id : "+this.trainId);
System.out.println("The Train name :"+this.trainName);
System.out.println("The train sourceStation is : "+this.sourceStation);
System.out.println("The train destinationStation is: "+this.destinationStation);
System.out.println("The trainType is : "+this.trainType);
//System.out.println("The totalBogies: "+this.totalBogies);
System.out.println("The total seats : "+this.totalSeats);
System.out.println("The train departureTime: "+this.departureTime);
System.out.println("The train arrivalTime : "+this.arrivalTime);
System.out.println("The train travelDuration : "+this.travelDuration);
System.out.println("The train ticketPrice: "+this.ticketPrice);
System.out.println("The train isRunning: "+this.isRunning);
System.out.println("The train hasAC : "+this.hasAC);
System.out.println("The train hasSleeper : "+this.hasSleeper);
System.out.println("The train operatingZone: "+this.operatingZone);
System.out.println("The  train totalStops: "+this.totalStops);
System.out.println("The trainStatus: "+this.trainStatus);
System.out.println("The totalEnginePower : "+this.totalEnginePower);
System.out.println("The train routeMap: "+this.routeMap);
System.out.println("The train managerName: "+this.managerName);

boggy.getBoggyDetails();
}

}