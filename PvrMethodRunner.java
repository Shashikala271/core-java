class PvrMethodRunner{

public static void main(String[] info){

Screen screen = new Screen();

Pvr pvr= new Pvr();

pvr.saveScreen(4,screen);

screen.screenId=3;
screen.screenName="Raj";
screen.screenTime="23:04";


pvr.getDetails();

}
}