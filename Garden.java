class Garden{

int gardenId;
Flower flower = new Flower();

Garden(){
System.out.println("Reference way");
}

Garden(int gardenId, Flower flower){
this.gardenId=gardenId;
this.flower=flower;
}

public boolean saveFlower(int gardenId, Flower flower){
boolean isFlowerSaved=false;
boolean isFlowerIdValid=false;
boolean isFlowerNameValid=false;
boolean isFlowerFragnaneValid=false;

this.flower=flower;

if(flower.flowerId>0){
isFlowerIdValid=true;
}
if(flower.flowerName!=null&&!flower.flowerName.isEmpty()){
isFlowerNameValid=true;
}

if(flower.flowerFragance!=null&&!flower.flowerFragance.isEmpty()){
isFlowerFragnaneValid=true;
}

isFlowerSaved=true;
return isFlowerSaved;
}

public void getDetails(){

System.out.println("Flower id : "+this.flower.flowerId);
System.out.println("Flower name : "+this.flower.flowerName);
System.out.println("Flower fragnane : "+this.flower.flowerFragance);

}

}