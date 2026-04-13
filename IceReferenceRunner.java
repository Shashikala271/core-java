class IceReferenceRunner{

public static void main(String [] info){

IceCream ice= new IceCream();

Flavour flavour = new Flavour();

ice.flavour=flavour;

flavour.flavourId=321;
flavour.flavourName="Choco";
flavour.flavourAvailable="Yes";

ice.getDetails();

}
}