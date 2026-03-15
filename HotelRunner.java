class HotelRunner{
public static void main(String[] hotelinfo){

Hotel hotel=new Hotel();
hotel.hotelId=1;
hotel.hotelName="Ram";

Floor floor=new Floor();
floor.floorNumber=3;
hotel.floor=floor;// hotel.floor=new Floor

hotel.getDetails();

Hotel hotel1=new Hotel();
hotel1.hotelId=2;
hotel1.hotelName="Raj";

Floor floor1=new Floor();
floor1.floorNumber=50;
hotel1.floor=floor;

hotel1.getDetails();


}


}