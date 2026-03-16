class Museum {

    int museumId;
    String museumName;
    String location;
    String city;
    String state;
    String country;
    int totalArtifacts;
    int totalVisitorsPerDay;
    int totalStaff;
    int establishedYear;
    String openingTime;
    String closingTime;
    boolean hasGuidedTours;
    boolean hasSecuritySystem;
    boolean hasDigitalDisplays;
    boolean hasParking;
    String directorName;
    String contactNumber;
    double annualRevenue;
    String museumStatus;

    Diamond diamond;

    public Museum(int museumId,String museumName,String location,String city,
    String state,String country,int totalArtifacts,int totalVisitorsPerDay,
    int totalStaff,int establishedYear,String openingTime,String closingTime,
    boolean hasGuidedTours,boolean hasSecuritySystem,boolean hasDigitalDisplays,
    boolean hasParking,String directorName,String contactNumber,
    double annualRevenue,String museumStatus,Diamond diamond){

        this.museumId=museumId;
        this.museumName=museumName;
        this.location=location;
        this.city=city;
        this.state=state;
        this.country=country;
        this.totalArtifacts=totalArtifacts;
        this.totalVisitorsPerDay=totalVisitorsPerDay;
        this.totalStaff=totalStaff;
        this.establishedYear=establishedYear;
        this.openingTime=openingTime;
        this.closingTime=closingTime;
        this.hasGuidedTours=hasGuidedTours;
        this.hasSecuritySystem=hasSecuritySystem;
        this.hasDigitalDisplays=hasDigitalDisplays;
        this.hasParking=hasParking;
        this.directorName=directorName;
        this.contactNumber=contactNumber;
        this.annualRevenue=annualRevenue;
        this.museumStatus=museumStatus;
        this.diamond=diamond;
    }

    public void getMuseumDetails(){

        System.out.println("------");
        System.out.println("Museum Details");
        System.out.println("museumId : "+this.museumId);
        System.out.println("museumName : "+this.museumName);
        System.out.println("location : "+this.location);
        System.out.println("city : "+this.city);
        System.out.println("state : "+this.state);
        System.out.println("country : "+this.country);
        System.out.println("totalArtifacts : "+this.totalArtifacts);
        System.out.println("totalVisitorsPerDay : "+this.totalVisitorsPerDay);
        System.out.println("totalStaff : "+this.totalStaff);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("openingTime : "+this.openingTime);
        System.out.println("closingTime : "+this.closingTime);
        System.out.println("hasGuidedTours : "+this.hasGuidedTours);
        System.out.println("hasSecuritySystem : "+this.hasSecuritySystem);
        System.out.println("hasDigitalDisplays : "+this.hasDigitalDisplays);
        System.out.println("hasParking : "+this.hasParking);
        System.out.println("directorName : "+this.directorName);
        System.out.println("contactNumber : "+this.contactNumber);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("museumStatus : "+this.museumStatus);

        diamond.getDiamondDetails();
    }
}