class Rythms {

    int shopId;
    String shopName;
    String location;
    String city;
    String state;
    String country;
    int totalInstruments;
    int totalEmployees;
    int dailyCustomers;
    int establishedYear;
    String openingTime;
    String closingTime;
    boolean sellsGuitars;
    boolean sellsKeyboards;
    boolean sellsDrums;
    boolean offersRepairService;
    String ownerName;
    String contactNumber;
    double annualRevenue;
    String shopStatus;

    MusicInstrument instrument;

    public Rythms(int shopId,String shopName,String location,String city,
    String state,String country,int totalInstruments,int totalEmployees,
    int dailyCustomers,int establishedYear,String openingTime,String closingTime,
    boolean sellsGuitars,boolean sellsKeyboards,boolean sellsDrums,
    boolean offersRepairService,String ownerName,String contactNumber,
    double annualRevenue,String shopStatus,MusicInstrument instrument){

        this.shopId=shopId;
        this.shopName=shopName;
        this.location=location;
        this.city=city;
        this.state=state;
        this.country=country;
        this.totalInstruments=totalInstruments;
        this.totalEmployees=totalEmployees;
        this.dailyCustomers=dailyCustomers;
        this.establishedYear=establishedYear;
        this.openingTime=openingTime;
        this.closingTime=closingTime;
        this.sellsGuitars=sellsGuitars;
        this.sellsKeyboards=sellsKeyboards;
        this.sellsDrums=sellsDrums;
        this.offersRepairService=offersRepairService;
        this.ownerName=ownerName;
        this.contactNumber=contactNumber;
        this.annualRevenue=annualRevenue;
        this.shopStatus=shopStatus;
        this.instrument=instrument;
    }

    public void getRythmsDetails(){

        System.out.println("------");
        System.out.println("Rythms Shop Details");
        System.out.println("shopId : "+this.shopId);
        System.out.println("shopName : "+this.shopName);
        System.out.println("location : "+this.location);
        System.out.println("city : "+this.city);
        System.out.println("state : "+this.state);
        System.out.println("country : "+this.country);
        System.out.println("totalInstruments : "+this.totalInstruments);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("dailyCustomers : "+this.dailyCustomers);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("openingTime : "+this.openingTime);
        System.out.println("closingTime : "+this.closingTime);
        System.out.println("sellsGuitars : "+this.sellsGuitars);
        System.out.println("sellsKeyboards : "+this.sellsKeyboards);
        System.out.println("sellsDrums : "+this.sellsDrums);
        System.out.println("offersRepairService : "+this.offersRepairService);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("contactNumber : "+this.contactNumber);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("shopStatus : "+this.shopStatus);

        instrument.getInstrumentDetails();
    }
}