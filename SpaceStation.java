class SpaceStation{

String name;
String agency;
String orbitType;
String location;
String purpose;
int modules;
int crewCapacity;
int launchYear;
double weight;
double cost;
boolean operational;
boolean international;

SpaceStation(String name,String agency,String orbitType,String location,String purpose){
this.name=name;
this.agency=agency;
this.orbitType=orbitType;
this.location=location;
this.purpose=purpose;
}

SpaceStation(int modules,int crewCapacity,int launchYear){
this.modules=modules;
this.crewCapacity=crewCapacity;
this.launchYear=launchYear;
}

SpaceStation(double weight,double cost){
this.weight=weight;
this.cost=cost;
}

SpaceStation(boolean operational,boolean international){
this.operational=operational;
this.international=international;
}

}