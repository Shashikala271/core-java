class GardenMethodRunner{

public static void main(String[] info){

Flower flower = new Flower();

Garden garden = new Garden();

garden.saveFlower(3,flower);

flower.flowerId=34;
flower.flowerName="Rose";
flower.flowerFragance="True";

garden.getDetails();


}

}