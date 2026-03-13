class Telescope{

String name;
String observatory;
String mirrorType;
String location;
String wavelength;
int diameter;
int launchYear;
int warranty;
double cost;
double weight;
boolean spaceBased;
boolean active;

Telescope(String name,String observatory,String mirrorType,String location,String wavelength){
this.name=name;
this.observatory=observatory;
this.mirrorType=mirrorType;
this.location=location;
this.wavelength=wavelength;
}

Telescope(int diameter,int launchYear,int warranty){
this.diameter=diameter;
this.launchYear=launchYear;
this.warranty=warranty;
}

Telescope(double cost,double weight){
this.cost=cost;
this.weight=weight;
}

Telescope(boolean spaceBased,boolean active){
this.spaceBased=spaceBased;
this.active=active;
}

}