class AutonomousRobot{

String name;
String manufacturer;
String purpose;
String sensorType;
String controlSystem;
int batteryLife;
int speed;
int warranty;
double price;
double weight;
boolean aiEnabled;
boolean obstacleDetection;

AutonomousRobot(String name,String manufacturer,String purpose,String sensorType,String controlSystem){
this.name=name;
this.manufacturer=manufacturer;
this.purpose=purpose;
this.sensorType=sensorType;
this.controlSystem=controlSystem;
}

AutonomousRobot(int batteryLife,int speed,int warranty){
this.batteryLife=batteryLife;
this.speed=speed;
this.warranty=warranty;
}

AutonomousRobot(double price,double weight){
this.price=price;
this.weight=weight;
}

AutonomousRobot(boolean aiEnabled,boolean obstacleDetection){
this.aiEnabled=aiEnabled;
this.obstacleDetection=obstacleDetection;
}

}