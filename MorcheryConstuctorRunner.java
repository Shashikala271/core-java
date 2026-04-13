class MorcheryConstuctorRunner{

public static void main(String[] info){


DeadBody body = new DeadBody();
Morchery morchery = new Morchery(34, body);


body.deadBodyId=567;
body.deadBodyName="Ram";
body.deadBodyLocation="DVG";

morchery.getDetails();

}


}