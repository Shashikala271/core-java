class PvrConstructorRunner{

public static void main(String[] info){

Screen screen = new Screen();

Pvr pvr= new Pvr(3,screen);


screen.screenId=3;
screen.screenName="Raj";
screen.screenTime="23:04";

pvr.getDetails();

}
}