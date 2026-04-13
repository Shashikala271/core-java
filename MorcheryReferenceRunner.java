class MorcheryReferenceRunner{

public static void main(String[] info){

Morchery morchery = new Morchery();

DeadBody body = new DeadBody();

morchery.body= body;

body.deadBodyId=567;
body.deadBodyName="Ram";
body.deadBodyLocation="DVG";

morchery.getDetails();

}


}