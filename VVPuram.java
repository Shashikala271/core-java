class VVPuram {

    int areaId;
    String areaName;
    String city;
    String state;
    String country;
    String famousFor;
    int totalStalls;
    int totalVisitorsPerDay;
    String nearestMetro;
    String nearestBusStop;
    boolean nightFoodStreet;
    boolean vegetarianFoods;
    boolean sweetShops;
    boolean streetPerformances;
    String peakSeason;
    String openingTime;
    String closingTime;
    int establishedYear;
    String localAuthority;
    String areaStatus;
	FoodStreet street;

    public void getVVPuramDetails(){

        System.out.println("-------");
        System.out.println("The VVPuram details : ");
        System.out.println("The areaName : "+this.areaName);
        System.out.println("The city : "+this.city);
        System.out.println("The state : "+this.state);
        System.out.println("The country : "+this.country);
        System.out.println("The famousFor : "+this.famousFor);
        System.out.println("The totalStalls : "+this.totalStalls);
        System.out.println("The totalVisitorsPerDay : "+this.totalVisitorsPerDay);
        System.out.println("The nearestMetro : "+this.nearestMetro);
        System.out.println("The nearestBusStop : "+this.nearestBusStop);
        System.out.println("The nightFoodStreet : "+this.nightFoodStreet);
        System.out.println("The vegetarianFoods : "+this.vegetarianFoods);
        System.out.println("The sweetShops : "+this.sweetShops);
        System.out.println("The streetPerformances : "+this.streetPerformances);
        System.out.println("The peakSeason : "+this.peakSeason);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The localAuthority : "+this.localAuthority);
        System.out.println("The areaStatus : "+this.areaStatus);
		street.getFoodStreetDetails();
    }
}