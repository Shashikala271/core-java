class FanMethodRunner{
public  static void main(String[] info){

Capacitor capacitor= new Capacitor();

Fan fan = new Fan();

fan.createCapacitor(3,capacitor);

capacitor.capacitorId=1;
capacitor.capacitorName="Air";
capacitor.uses="AC, Charger";

fan.getDetails();
}



}