class TableManager{


static void seatGuest(String name,int seatNo){
	System.out.println("seat Guest invoked...");
	System.out.println("The name of the guest is: "+name);
	System.out.println("The Seat no of the guest is: "+seatNo);
	
	Waiter.takeOrder("Pizza");
	System.out.println("seat Guest ended..");
	System.out.println();
}

}