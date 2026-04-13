class FoodConstructorRunner{

public static void main(String[] info){


Stall stall= new Stall();
FoodStreet food = new FoodStreet(3,stall);


stall.stallId=23;
stall.stallName="Chats";
stall.stallLocation="Bengluru";

food.getDetails();

}


}