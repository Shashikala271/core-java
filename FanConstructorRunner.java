class FanConstructorRunner{
public static void main(String [] info){


Capacitor capacitor= new Capacitor();
Fan fan= new Fan(2,capacitor);

capacitor.capacitorId=1;
capacitor.capacitorName="Usha";
capacitor.uses="Fan";

fan.getDetails();

}
}