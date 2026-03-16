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
    boolean sightseeingIncluded;
    boolean guideAvailable;
    String startDate;
    String endDate;
    int maxPeople;
    int minPeople;
    String packageCategory;
    String travelAgency;
    String country;
    String city;
    String packageStatus;

    public Package(int packageId,String packageName,String destination,
    int durationDays,int durationNights,double price,String transportType,
    String hotelType,boolean foodIncluded,boolean sightseeingIncluded,
    boolean guideAvailable,String startDate,String endDate,int maxPeople,
    int minPeople,String packageCategory,String travelAgency,
    String country,String city,String packageStatus){

        this.packageId=packageId;
        this.packageName=packageName;
        this.destination=destination;
        this.durationDays=durationDays;
        this.durationNights=durationNights;
        this.price=price;
        this.transportType=transportType;
        this.hotelType=hotelType;
        this.foodIncluded=foodIncluded;
        this.sightseeingIncluded=sightseeingIncluded;
        this.guideAvailable=guideAvailable;
        this.startDate=startDate;
        this.endDate=endDate;
        this.maxPeople=maxPeople;
        this.minPeople=minPeople;
        this.packageCategory=packageCategory;
        this.travelAgency=travelAgency;
        this.country=country;
        this.city=city;
        this.packageStatus=packageStatus;
    }

    public void getPackageDetails(){

        System.out.println("------ Package Details ------");
        System.out.println("packageId : "+this.packageId);
        System.out.println("packageName : "+this.packageName);
        System.out.println("destination : "+this.destination);
        System.out.println("durationDays : "+this.durationDays);
        System.out.println("durationNights : "+this.durationNights);
        System.out.println("price : "+this.price);
        System.out.println("transportType : "+this.transportType);
        System.out.println("hotelType : "+this.hotelType);
        System.out.println("foodIncluded : "+this.foodIncluded);
        System.out.println("sightseeingIncluded : "+this.sightseeingIncluded);
        System.out.println("guideAvailable : "+this.guideAvailable);
        System.out.println("startDate : "+this.startDate);
        System.out.println("endDate : "+this.endDate);
        System.out.println("maxPeople : "+this.maxPeople);
        System.out.println("minPeople : "+this.minPeople);
        System.out.println("packageCategory : "+this.packageCategory);
        System.out.println("travelAgency : "+this.travelAgency);
        System.out.println("country : "+this.country);
        System.out.println("city : "+this.city);
        System.out.println("packageStatus : "+this.packageStatus);
    }
}