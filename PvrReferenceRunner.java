class PvrReferenceRunner{

public static void main(String[] info){

Pvr pvr= new Pvr();

Screen screen = new Screen();

pvr.screen=screen;

screen.screenId=3;
screen.screenName="Raj";
screen.screenTime="23:04";

pvr.getDetails();

}
}