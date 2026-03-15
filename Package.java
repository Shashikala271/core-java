class Package {

    int packageId;
    String packageName;
    String destination;
    int durationDays;
    int durationNights;
    double price;
    String transportType;
    String hotelType;
    boolean foodIncluded;
    boolean guideAvailable;
    boolean insuranceIncluded;
    String departureCity;
    String arrivalCity;
    String travelSeason;
    int maxPeople;
    int minPeople;
    String packageCategory;
    String packageDescription;
    int popularityRank;
    String packageStatus;

    public void getPackageDetails(){

        System.out.println("-------");
        System.out.println("The Package details : ");
        System.out.println("The packageName : "+this.packageName);
        System.out.println("The destination : "+this.destination);
        System.out.println("The durationDays : "+this.durationDays);
        System.out.println("The durationNights : "+this.durationNights);
        System.out.println("The price : "+this.price);
        System.out.println("The transportType : "+this.transportType);
        System.out.println("The hotelType : "+this.hotelType);
        System.out.println("The foodIncluded : "+this.foodIncluded);
        System.out.println("The guideAvailable : "+this.guideAvailable);
        System.out.println("The insuranceIncluded : "+this.insuranceIncluded);
        System.out.println("The departureCity : "+this.departureCity);
        System.out.println("The arrivalCity : "+this.arrivalCity);
        System.out.println("The travelSeason : "+this.travelSeason);
        System.out.println("The maxPeople : "+this.maxPeople);
        System.out.println("The minPeople : "+this.minPeople);
        System.out.println("The packageCategory : "+this.packageCategory);
        System.out.println("The packageDescription : "+this.packageDescription);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The packageStatus : "+this.packageStatus);
    }
}