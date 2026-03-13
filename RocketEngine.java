class RocketEngine{

String name;
String manufacturer;
String fuelType;
String cycleType;
String rocket;
int thrust;
int chambers;
int warranty;
double weight;
double cost;
boolean reusable;
boolean cryogenic;

RocketEngine(String name,String manufacturer,String fuelType,String cycleType,String rocket){
this.name=name;
this.manufacturer=manufacturer;
this.fuelType=fuelType;
this.cycleType=cycleType;
this.rocket=rocket;
}

RocketEngine(int thrust,int chambers,int warranty){
this.thrust=thrust;
this.chambers=chambers;
this.warranty=warranty;
}

RocketEngine(double weight,double cost){
this.weight=weight;
this.cost=cost;
}

RocketEngine(boolean reusable,boolean cryogenic){
this.reusable=reusable;
this.cryogenic=cryogenic;
}

}