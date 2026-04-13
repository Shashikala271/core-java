class TrafficReferenceRunner{

public static void main(String[] info){

Traffic traffic = new Traffic();

Cop cop= new Cop();

traffic.cop=cop;

cop.copId=2;
cop.copName="Ram";
cop.copArea="Rajajinagar";

traffic.getDetails();

}

}