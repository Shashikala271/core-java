class TrafficMethodRunner{

public static void main(String[] info){


Cop cop= new Cop();

Traffic traffic = new Traffic();

traffic.saveCop(3,cop);


cop.copId=2;
cop.copName="Ram";
cop.copArea="Rajajinagar";

traffic.getDetails();

}

}