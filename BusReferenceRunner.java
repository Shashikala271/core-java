class BusReferenceRunner{

public static void main(String[] info){

Adhaar adhaar= new Adhaar();

FreeBusTravel bus= new FreeBusTravel();

bus.adhaar=adhaar;

adhaar.adhaarId=443;
adhaar.adhaarNumber=456702754191009L;
adhaar.name="Ram";

bus.getDetails();

}


}