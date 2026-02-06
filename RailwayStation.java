class RailwayStation{
public static void main(String[] railway){


String stationName = "Majestic Railway Station";
String stationCode = "SBC";
String location = "Bangalore";

String platforms[] = {"Platform 1", "Platform 2", "Platform 3", "Platform 4"};
String trainNames[] = {"Shatabdi Express", "Rajdhani Express", "Intercity Express", "Passenger Train"};
String destinations[] = {"Mysore", "Delhi", "Chennai", "Hubli"};

System.out.println("The name of the station: "+stationName);
System.out.println("Station code is: "+stationCode);
System.out.println("Location of the RailwayStation is: "+location);
System.out.println();
System.out.println("The number of platforms avaliable are: "+platforms.length);
for(String platform: platforms) System.out.println(platform);
System.out.println();
System.out.println("The number of trains avaliable are: "+trainNames.length);
for(String trainName: trainNames) System.out.println(trainName);
System.out.println();
System.out.println("The number of destinations are: "+destinations.length);
for(String destination:destinations) System.out.println(destination);



}
}