class NecklaceRunner{

public static void main(String[] args){

Necklace n1 = new Necklace("Tanishq","Gold","Yellow","Traditional","Diamond");

System.out.println("Brand: "+n1.brand);
System.out.println("Material: "+n1.material);
System.out.println("Color: "+n1.color);
System.out.println("Design: "+n1.design);
System.out.println("Stone Type: "+n1.stoneType);

Necklace n2 = new Necklace(24,10,2);

System.out.println("Length: "+n2.length);
System.out.println("Stone Count: "+n2.stoneCount);
System.out.println("Warranty: "+n2.warranty);

Necklace n3 = new Necklace(75000,35.5);

System.out.println("Price: "+n3.price);
System.out.println("Weight: "+n3.weight);

Necklace n4 = new Necklace(true,true);

System.out.println("Gold: "+n4.gold);
System.out.println("Adjustable: "+n4.adjustable);

}
}