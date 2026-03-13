class Submarine{

String name;
String country;
String type;
String propulsion;
String mission;
int crew;
int torpedoes;
int warranty;
double length;
double weight;
boolean nuclearPowered;
boolean stealth;

Submarine(String name,String country,String type,String propulsion,String mission){
this.name=name;
this.country=country;
this.type=type;
this.propulsion=propulsion;
this.mission=mission;
}

Submarine(int crew,int torpedoes,int warranty){
this.crew=crew;
this.torpedoes=torpedoes;
this.warranty=warranty;
}

Submarine(double length,double weight){
this.length=length;
this.weight=weight;
}

Submarine(boolean nuclearPowered,boolean stealth){
this.nuclearPowered=nuclearPowered;
this.stealth=stealth;
}

}