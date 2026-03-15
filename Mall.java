class Mall {

    int mallId;
    String mallName;
    String location;
    String city;
    String state;
    int totalFloors;
    int totalShops;
    int parkingCapacity;
    double totalArea;
    String openingTime;
    String closingTime;
    boolean hasFoodCourt;
    boolean hasCinema;
    boolean hasGamingZone;
    boolean hasParking;
    String ownerName;
    int establishedYear;
    String securityAgency;
    String contactNumber;
    double maintenanceCost;
    Shop shop;
	
	public void getMallDetails(){
	
	System.out.println("-----------------------");
	System.out.println("The Mall Details: ");
	System.out.println("The Mall Id : "+this.mallId);
	System.out.println("The Mall Name : "+this.mallName);
	System.out.println("The Mall Location : "+this.location);
	System.out.println("The mall city : "+this.city);
	System.out.println("The mall state : "+this.state);
	System.out.println("The mall totalFloors : "+this.totalFloors);
	System.out.println("The mall totalShops :"+this.totalShops);
	System.out.println("The parkingCapacity : "+this.parkingCapacity);
	System.out.println("The totalArea : "+this.totalArea);
	System.out.println("The openingTime :"+this.openingTime);
	System.out.println("The closingTime : "+this.closingTime);
	System.out.println("The mall hasFoodCourt : "+this.hasFoodCourt);
	System.out.println("The mall hasCinema : "+this.hasCinema);
	System.out.println("The mall hasGamingZone: "+this.hasGamingZone);
	System.out.println("The mall hasParking : "+this.hasParking);
	System.out.println("The mall ownerName : "+this.ownerName);
	System.out.println("The mall establishedYear "+this.establishedYear);
	System.out.println("The mall has securityAgency : "+this.securityAgency);
	System.out.println("The mall contactNumber : "+this.contactNumber);
	System.out.println("The mall maintenanceCost : "+this.maintenanceCost);
	
	shop.getShopDetails(); 
	}
}