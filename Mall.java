class Mall {

    int mallId;
    String mallName;
    String location;
    String city;
    String state;
    String country;
    int totalFloors;
    int totalShops;
    int parkingCapacity;
    int totalEmployees;
    String openingTime;
    String closingTime;
    boolean hasFoodCourt;
    boolean hasCinema;
    boolean hasGamingZone;
    boolean hasWifi;
    String ownerName;
    int establishedYear;
    String contactNumber;
    double annualRevenue;

    Shop shop;

    public Mall(int mallId,String mallName,String location,String city,
    String state,String country,int totalFloors,int totalShops,
    int parkingCapacity,int totalEmployees,String openingTime,
    String closingTime,boolean hasFoodCourt,boolean hasCinema,
    boolean hasGamingZone,boolean hasWifi,String ownerName,
    int establishedYear,String contactNumber,double annualRevenue,
    Shop shop){

        this.mallId=mallId;
        this.mallName=mallName;
        this.location=location;
        this.city=city;
        this.state=state;
        this.country=country;
        this.totalFloors=totalFloors;
        this.totalShops=totalShops;
        this.parkingCapacity=parkingCapacity;
        this.totalEmployees=totalEmployees;
        this.openingTime=openingTime;
        this.closingTime=closingTime;
        this.hasFoodCourt=hasFoodCourt;
        this.hasCinema=hasCinema;
        this.hasGamingZone=hasGamingZone;
        this.hasWifi=hasWifi;
        this.ownerName=ownerName;
        this.establishedYear=establishedYear;
        this.contactNumber=contactNumber;
        this.annualRevenue=annualRevenue;
        this.shop=shop;
    }

    public void getMallDetails(){

        System.out.println("-------");
        System.out.println("Mall Details");
        System.out.println("mallId : "+this.mallId);
        System.out.println("mallName : "+this.mallName);
        System.out.println("location : "+this.location);
        System.out.println("city : "+this.city);
        System.out.println("state : "+this.state);
        System.out.println("country : "+this.country);
        System.out.println("totalFloors : "+this.totalFloors);
        System.out.println("totalShops : "+this.totalShops);
        System.out.println("parkingCapacity : "+this.parkingCapacity);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("openingTime : "+this.openingTime);
        System.out.println("closingTime : "+this.closingTime);
        System.out.println("hasFoodCourt : "+this.hasFoodCourt);
        System.out.println("hasCinema : "+this.hasCinema);
        System.out.println("hasGamingZone : "+this.hasGamingZone);
        System.out.println("hasWifi : "+this.hasWifi);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("contactNumber : "+this.contactNumber);
        System.out.println("annualRevenue : "+this.annualRevenue);

        shop.getShopDetails();
    }
}