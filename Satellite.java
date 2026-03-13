class Satellite{

String name;
String agency;
String orbitType;
String purpose;
String launchVehicle;
int launchYear;
int missionDuration;
int solarPanels;
double weight;
double cost;
boolean active;
boolean communication;

Satellite(String name,String agency,String orbitType,String purpose,String launchVehicle){
this.name=name;
this.agency=agency;
this.orbitType=orbitType;
this.purpose=purpose;
this.launchVehicle=launchVehicle;
}

Satellite(int launchYear,int missionDuration,int solarPanels){
this.launchYear=launchYear;
this.missionDuration=missionDuration;
this.solarPanels=solarPanels;
}

Satellite(double weight,double cost){
this.weight=weight;
this.cost=cost;
}

Satellite(boolean active,boolean communication){
this.active=active;
this.communication=communication;
}

}