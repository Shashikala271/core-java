class CoffeeMachineRunner{

public static void main(String[] args){

CoffeeMachine c1 = new CoffeeMachine("Philips","CM100","Black","Automatic","Electric");

System.out.println("Brand: "+c1.brand);
System.out.println("Model: "+c1.model);
System.out.println("Color: "+c1.color);
System.out.println("Type: "+c1.type);
System.out.println("Power Source: "+c1.powerSource);

CoffeeMachine c2 = new CoffeeMachine(2,5,2);

System.out.println("Capacity: "+c2.capacity);
System.out.println("Temperature Levels: "+c2.temperatureLevels);
System.out.println("Warranty: "+c2.warranty);

CoffeeMachine c3 = new CoffeeMachine(15000,3.5);

System.out.println("Price: "+c3.price);
System.out.println("Weight: "+c3.weight);

CoffeeMachine c4 = new CoffeeMachine(true,true);

System.out.println("Auto Clean: "+c4.autoClean);
System.out.println("Milk Frother: "+c4.milkFrother);

}
}