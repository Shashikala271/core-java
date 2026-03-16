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
    int staffCount;
    String openingTime;
    String closingTime;
    boolean hasWaterPark;
    boolean hasDryRides;
    boolean hasFoodCourt;
    boolean hasParking;
    String ownerName;
    int establishedYear;
    String contactNumber;
    double annualRevenue;

    LazyPool lazyPool;

    public Wonderla(int parkId,String parkName,String location,String city,
    String state,String country,int totalRides,int totalPools,int dailyVisitors,
    int staffCount,String openingTime,String closingTime,boolean hasWaterPark,
    boolean hasDryRides,boolean hasFoodCourt,boolean hasParking,String ownerName,
    int establishedYear,String contactNumber,double annualRevenue,
    LazyPool lazyPool){

        this.parkId=parkId;
        this.parkName=parkName;
        this.location=location;
        this.city=city;
        this.state=state;
        this.country=country;
        this.totalRides=totalRides;
        this.totalPools=totalPools;
        this.dailyVisitors=dailyVisitors;
        this.staffCount=staffCount;
        this.openingTime=openingTime;
        this.closingTime=closingTime;
        this.hasWaterPark=hasWaterPark;
        this.hasDryRides=hasDryRides;
        this.hasFoodCourt=hasFoodCourt;
        this.hasParking=hasParking;
        this.ownerName=ownerName;
        this.establishedYear=establishedYear;
        this.contactNumber=contactNumber;
        this.annualRevenue=annualRevenue;
        this.lazyPool=lazyPool;
    }

    public void getWonderlaDetails(){

        System.out.println("------");
        System.out.println("Wonderla Details");
        System.out.println("parkId : "+this.parkId);
        System.out.println("parkName : "+this.parkName);
        System.out.println("location : "+this.location);
        System.out.println("city : "+this.city);
        System.out.println("state : "+this.state);
        System.out.println("country : "+this.country);
        System.out.println("totalRides : "+this.totalRides);
        System.out.println("totalPools : "+this.totalPools);
        System.out.println("dailyVisitors : "+this.dailyVisitors);
        System.out.println("staffCount : "+this.staffCount);
        System.out.println("openingTime : "+this.openingTime);
        System.out.println("closingTime : "+this.closingTime);
        System.out.println("hasWaterPark : "+this.hasWaterPark);
        System.out.println("hasDryRides : "+this.hasDryRides);
        System.out.println("hasFoodCourt : "+this.hasFoodCourt);
        System.out.println("hasParking : "+this.hasParking);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("contactNumber : "+this.contactNumber);
        System.out.println("annualRevenue : "+this.annualRevenue);

        lazyPool.getLazyPoolDetails();
    }
}