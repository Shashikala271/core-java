class BigDaddy {

    int casinoId;
    String casinoName;
    String location;
    String city;
    String state;
    String country;
    int totalFloors;
    int totalGames;
    int totalTables;
    int totalEmployees;
    String openingTime;
    String closingTime;
    boolean hasRestaurant;
    boolean hasBar;
    boolean hasLiveMusic;
    boolean hasVIPRoom;
    String ownerName;
    int establishedYear;
    String contactNumber;
    double annualRevenue;
	Casino casino;

    public void getBigDaddyDetails(){

        System.out.println("-------");
        System.out.println("The BigDaddy Casino details : ");
        System.out.println("The casinoName : "+this.casinoName);
        System.out.println("The location : "+this.location);
        System.out.println("The city : "+this.city);
        System.out.println("The state : "+this.state);
        System.out.println("The country : "+this.country);
        System.out.println("The totalFloors : "+this.totalFloors);
        System.out.println("The totalGames : "+this.totalGames);
        System.out.println("The totalTables : "+this.totalTables);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The hasRestaurant : "+this.hasRestaurant);
        System.out.println("The hasBar : "+this.hasBar);
        System.out.println("The hasLiveMusic : "+this.hasLiveMusic);
        System.out.println("The hasVIPRoom : "+this.hasVIPRoom);
        System.out.println("The ownerName : "+this.ownerName);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The annualRevenue : "+this.annualRevenue);
		casino.getCasinoDetails();
    }
}