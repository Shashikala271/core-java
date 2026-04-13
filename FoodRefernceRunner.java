class FoodRefernceRunner{

public static void main(String[] info){

FoodStreet food = new FoodStreet();

Stall stall= new Stall();

food.stall=stall;

stall.stallId=23;
stall.stallName="Chats";
stall.stallLocation="Bengluru";

food.getDetails();

}


}