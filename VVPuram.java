class VVPuram {

    int streetId;
    String streetName;
    String location;
    String city;
    String state;
    String country;
    int establishedYear;
    int totalStalls;
    int dailyVisitors;
    double annualRevenue;
    String famousFor;
    boolean nightMarket;
    boolean touristSpot;
    boolean parkingAvailable;
    boolean securityAvailable;
    String openingTime;
    String closingTime;
    int rating;
    String managingAuthority;
    String streetStatus;

    FoodStreet foodStreet;

    public VVPuram(int streetId,String streetName,String location,
    String city,String state,String country,int establishedYear,
    int totalStalls,int dailyVisitors,double annualRevenue,
    String famousFor,boolean nightMarket,boolean touristSpot,
    boolean parkingAvailable,boolean securityAvailable,
    String openingTime,String closingTime,int rating,
    String managingAuthority,String streetStatus,
    FoodStreet foodStreet){

        this.streetId=streetId;
        this.streetName=streetName;
        this.location=location;
        this.city=city;
        this.state=state;
        this.country=country;
        this.establishedYear=establishedYear;
        this.totalStalls=totalStalls;
        this.dailyVisitors=dailyVisitors;
        this.annualRevenue=annualRevenue;
        this.famousFor=famousFor;
        this.nightMarket=nightMarket;
        this.touristSpot=touristSpot;
        this.parkingAvailable=parkingAvailable;
        this.securityAvailable=securityAvailable;
        this.openingTime=openingTime;
        this.closingTime=closingTime;
        this.rating=rating;
        this.managingAuthority=managingAuthority;
        this.streetStatus=streetStatus;
        this.foodStreet=foodStreet;
    }

    public void getVVPuramDetails(){

        System.out.println("------ VVPuram Food Street Details ------");
        System.out.println("streetId : "+this.streetId);
        System.out.println("streetName : "+this.streetName);
        System.out.println("location : "+this.location);
        System.out.println("city : "+this.city);
        System.out.println("state : "+this.state);
        System.out.println("country : "+this.country);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("totalStalls : "+this.totalStalls);
        System.out.println("dailyVisitors : "+this.dailyVisitors);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("famousFor : "+this.famousFor);
        System.out.println("nightMarket : "+this.nightMarket);
        System.out.println("touristSpot : "+this.touristSpot);
        System.out.println("parkingAvailable : "+this.parkingAvailable);
        System.out.println("securityAvailable : "+this.securityAvailable);
        System.out.println("openingTime : "+this.openingTime);
        System.out.println("closingTime : "+this.closingTime);
        System.out.println("rating : "+this.rating);
        System.out.println("managingAuthority : "+this.managingAuthority);
        System.out.println("streetStatus : "+this.streetStatus);

        foodStreet.getFoodStreetDetails();
    }
}