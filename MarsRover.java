class MarsRover{

String name;
String agency;
String landingSite;
String missionType;
String powerSource;
int launchYear;
int missionDays;
int cameras;
double weight;
double cost;
boolean autonomous;
boolean active;

MarsRover(String name,String agency,String landingSite,String missionType,String powerSource){
this.name=name;
this.agency=agency;
this.landingSite=landingSite;
this.missionType=missionType;
this.powerSource=powerSource;
}

MarsRover(int launchYear,int missionDays,int cameras){
this.launchYear=launchYear;
this.missionDays=missionDays;
this.cameras=cameras;
}

MarsRover(double weight,double cost){
this.weight=weight;
this.cost=cost;
}

MarsRover(boolean autonomous,boolean active){
this.autonomous=autonomous;
this.active=active;
}

}