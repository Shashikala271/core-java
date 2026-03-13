class RefrigeratorRunner{

public static void main(String[] args){

Refrigerator r1 = new Refrigerator("LG","GLX500","Silver","DoubleDoor","5Star");

System.out.println("Brand: "+r1.brand);
System.out.println("Model: "+r1.model);
System.out.println("Color: "+r1.color);
System.out.println("Cooling Type: "+r1.coolingType);
System.out.println("Energy Rating: "+r1.energyRating);

Refrigerator r2 = new Refrigerator(500,4,3);

System.out.println("Capacity: "+r2.capacity);
System.out.println("Shelves: "+r2.shelves);
System.out.println("Warranty: "+r2.warranty);

Refrigerator r3 = new Refrigerator(65000,80);

System.out.println("Price: "+r3.price);
System.out.println("Weight: "+r3.weight);

Refrigerator r4 = new Refrigerator(true,true);

System.out.println("Inverter: "+r4.inverter);
System.out.println("Frost Free: "+r4.frostFree);

}
}