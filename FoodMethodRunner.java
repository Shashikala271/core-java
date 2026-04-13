class FoodMethodRunner{

public static void main(String[] info){


Stall stall= new Stall();
FoodStreet food = new FoodStreet();

food.saveStall(45,stall);
stall.stallId=23;
stall.stallName="Chats";
stall.stallLocation="Bengluru";

food.getDetails();

}


}