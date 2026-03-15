class Hotel{

int hotelId;
String hotelName;
Floor floor;

/*Hotel(){
	System.out.println("Default Constructor invoked...");
}*/

public void getDetails(){
	System.out.println("-------------------");
	System.out.println("Hotel details are: ");
	System.out.println("The Hotel Id is : "+this.hotelId);
	System.out.println("The Hotel name is : "+this.hotelName);
	System.out.println("The floor number is : "+floor.floorNumber);
	floor.getFloorDetails();
}

}