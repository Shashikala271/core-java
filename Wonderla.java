class Wonderla {

    int parkId;
    String parkName;
    String location;
    String city;
    String state;
    String country;
    int totalRides;
    int totalPools;
    int dailyVisitors;
    String openingTime;
    String closingTime;
    boolean hasWaterRides;
    boolean hasDryRides;
    boolean hasFoodCourt;
    boolean hasLockerFacility;
    String parkManager;
    int establishedYear;
    String contactNumber;
    double ticketPrice;
    double annualRevenue;
	LazyPool pool;

    public void getWonderlaDetails(){

        System.out.println("-------");
        System.out.println("The Wonderla details : ");
        System.out.println("The parkName : "+this.parkName);
        System.out.println("The location : "+this.location);
        System.out.println("The city : "+this.city);
        System.out.println("The state : "+this.state);
        System.out.println("The country : "+this.country);
        System.out.println("The totalRides : "+this.totalRides);
        System.out.println("The totalPools : "+this.totalPools);
        System.out.println("The dailyVisitors : "+this.dailyVisitors);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The hasWaterRides : "+this.hasWaterRides);
        System.out.println("The hasDryRides : "+this.hasDryRides);
        System.out.println("The hasFoodCourt : "+this.hasFoodCourt);
        System.out.println("The hasLockerFacility : "+this.hasLockerFacility);
        System.out.println("The parkManager : "+this.parkManager);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The ticketPrice : "+this.ticketPrice);
        System.out.println("The annualRevenue : "+this.annualRevenue);
		pool.getLazyPoolDetails();
    }
}