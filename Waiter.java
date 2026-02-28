class Waiter{

static void takeOrder(String dish){

System.out.println("take Order invoked..");
System.out.println("The ordered dish is: "+dish);
OrderSystem.sendToKitchen();
System.out.println("take Order ended...");

}

}