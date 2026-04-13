class FanReferenceRunner{

public static void main(String[] info){

Fan fan= new Fan();

Capacitor capacitor= new Capacitor();

fan.capacitor=capacitor;


capacitor.capacitorId=1;
capacitor.capacitorName="bajaj";
capacitor.uses="in Fan";

fan.getDetails();

}
}