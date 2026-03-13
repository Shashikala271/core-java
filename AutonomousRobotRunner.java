class AutonomousRobotRunner{

public static void main(String[] args){

AutonomousRobot r1=new AutonomousRobot("Atlas","BostonDynamics","Rescue","Lidar","AIControl");

System.out.println("Name: "+r1.name);
System.out.println("Manufacturer: "+r1.manufacturer);
System.out.println("Purpose: "+r1.purpose);
System.out.println("Sensor Type: "+r1.sensorType);
System.out.println("Control System: "+r1.controlSystem);

AutonomousRobot r2=new AutonomousRobot(10,5,2);

System.out.println("Battery Life: "+r2.batteryLife);
System.out.println("Speed: "+r2.speed);
System.out.println("Warranty: "+r2.warranty);

AutonomousRobot r3=new AutonomousRobot(500000,120.5);

System.out.println("Price: "+r3.price);
System.out.println("Weight: "+r3.weight);

AutonomousRobot r4=new AutonomousRobot(true,true);

System.out.println("AI Enabled: "+r4.aiEnabled);
System.out.println("Obstacle Detection: "+r4.obstacleDetection);

}
}