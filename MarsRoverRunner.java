class MarsRoverRunner{

public static void main(String[] args){

MarsRover m1=new MarsRover("Perseverance","NASA","Jezero Crater","Exploration","Nuclear");

System.out.println(m1.name);
System.out.println(m1.agency);
System.out.println(m1.landingSite);
System.out.println(m1.missionType);
System.out.println(m1.powerSource);

MarsRover m2=new MarsRover(2020,687,23);

System.out.println(m2.launchYear);
System.out.println(m2.missionDays);
System.out.println(m2.cameras);

MarsRover m3=new MarsRover(1025,2500);

System.out.println(m3.weight);
System.out.println(m3.cost);

MarsRover m4=new MarsRover(true,true);

System.out.println(m4.autonomous);
System.out.println(m4.active);

}
}