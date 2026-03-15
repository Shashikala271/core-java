class TrainRunner{

public static void main(String[] traininfo){

Train train =new Train();
train.trainId=1;
train.trainName="Golgumbz";
train.sourceStation="Benglore";
train.destinationStation="Davangere";
train.trainType="AC";
train.totalSeats=3000;
train.departureTime="23:09:00";
train.arrivalTime="23:09:00";
train.travelDuration=4;
train.ticketPrice=2000.00;
train.isRunning=true;
train.hasAC=true;
train.hasSleeper=true;
train.operatingZone="Station";
train.totalStops=20;
train.trainStatus="Delayed";
train.totalEnginePower=30;
train.routeMap="Google Map";
train.managerName="Ram";

Boggy boggy=new Boggy();
train.boggy=boggy;
boggy.boggyId=4402;
boggy.boggyType="AC";
boggy.totalSeats=90;
boggy.occupySeats=34;
boggy.vacantSeats=56;
boggy.boggyStatus="Delayed";
boggy.boggyWeight=526.00;
boggy.hasWashroom=true;
boggy.hasChargingPoints=true;
boggy.hasAc=10.00;
boggy.boggyNumber=4543;
boggy.attachedTrain="Yes";
boggy.manufacturerDate="03:03:2000";
boggy.boggyLength=34;
boggy.boggyHeight=45;
boggy.boggyColor="Blue";
boggy.maintenanceInterval=23;
boggy.lastMaintenanceDate="01-10-2000";
boggy.boggyPosition="Straight";
boggy.isLuxury=true;


train.getTrainDetails();

}


}