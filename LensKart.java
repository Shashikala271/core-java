class LensKart {

    int storeId;
    String storeName;
    String location;
    String city;
    String state;
    String country;
    int totalEmployees;
    int totalFramesAvailable;
    int totalCustomersPerDay;
    String openingTime;
    String closingTime;
    boolean hasEyeTestService;
    boolean hasOnlineOrders;
    boolean hasHomeDelivery;
    boolean hasReturnPolicy;
    String storeManager;
    int establishedYear;
    String contactNumber;
    double dailyRevenue;
    String storeType;
	Frame frame;

    public void getLensKartDetails(){

        System.out.println("-------");
        System.out.println("The LensKart Store details : ");
        System.out.println("The storeName : "+this.storeName);
        System.out.println("The location : "+this.location);
        System.out.println("The city : "+this.city);
        System.out.println("The state : "+this.state);
        System.out.println("The country : "+this.country);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The totalFramesAvailable : "+this.totalFramesAvailable);
        System.out.println("The totalCustomersPerDay : "+this.totalCustomersPerDay);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The hasEyeTestService : "+this.hasEyeTestService);
        System.out.println("The hasOnlineOrders : "+this.hasOnlineOrders);
        System.out.println("The hasHomeDelivery : "+this.hasHomeDelivery);
        System.out.println("The hasReturnPolicy : "+this.hasReturnPolicy);
        System.out.println("The storeManager : "+this.storeManager);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The dailyRevenue : "+this.dailyRevenue);
        System.out.println("The storeType : "+this.storeType);
		frame.getFrameDetails();
    }
}