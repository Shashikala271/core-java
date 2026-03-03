class MilitaryHotelRunner{

public static void main(String[] hotel){


MilitaryHotel militaryhotel=new MilitaryHotel();

militaryhotel.hotelName="Sumadhura";
militaryhotel.location="Rajajinagar";
militaryhotel.rating=5;
militaryhotel.isOpen=true;
militaryhotel.seatingCapacity=20;

System.out.println("The hotel name is :"+militaryhotel.hotelName);
System.out.println("The location is: "+militaryhotel.location);
System.out.println("The hotel rating is :"+militaryhotel.rating);
System.out.println("Is hotel open: "+militaryhotel.isOpen);
System.out.println("The seatingCapacity is: "+militaryhotel.seatingCapacity);

}


}