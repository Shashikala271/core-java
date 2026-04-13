class IceMethodRunner{

public static void main(String [] info){

Flavour flavour = new Flavour();

IceCream ice= new IceCream();

ice.saveFlavour(21, flavour);

flavour.flavourId=321;
flavour.flavourName="Choco";
flavour.flavourAvailable="Yes";

ice.getDetails();

}
}