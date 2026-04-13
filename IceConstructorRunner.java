class IceConstructorRunner{

public static void main(String [] info){

Flavour flavour = new Flavour();

IceCream ice= new IceCream(899, flavour);


flavour.flavourId=321;
flavour.flavourName="Choco";
flavour.flavourAvailable="Yes";

ice.getDetails();

}
}