class Bogie {

    int bogieId;
    String bogieType;
    int seatCapacity;
    int bogieNumber;
    boolean isAC;
    boolean hasChargingPort;
    boolean hasWifi;
    String coachColor;
    String manufacturer;
    int manufacturingYear;
    double weight;
    String material;
    String maintenanceStatus;
    String routeType;
    boolean hasToilet;
    int windowCount;
    String bogieCategory;
    String safetyRating;
    double price;
    String status;

    public Bogie(int bogieId,String bogieType,int seatCapacity,int bogieNumber,
    boolean isAC,boolean hasChargingPort,boolean hasWifi,String coachColor,
    String manufacturer,int manufacturingYear,double weight,String material,
    String maintenanceStatus,String routeType,boolean hasToilet,int windowCount,
    String bogieCategory,String safetyRating,double price,String status){

        this.bogieId=bogieId;
        this.bogieType=bogieType;
        this.seatCapacity=seatCapacity;
        this.bogieNumber=bogieNumber;
        this.isAC=isAC;
        this.hasChargingPort=hasChargingPort;
        this.hasWifi=hasWifi;
        this.coachColor=coachColor;
        this.manufacturer=manufacturer;
        this.manufacturingYear=manufacturingYear;
        this.weight=weight;
        this.material=material;
        this.maintenanceStatus=maintenanceStatus;
        this.routeType=routeType;
        this.hasToilet=hasToilet;
        this.windowCount=windowCount;
        this.bogieCategory=bogieCategory;
        this.safetyRating=safetyRating;
        this.price=price;
        this.status=status;
    }

    public void getBogieDetails(){

        System.out.println("-------");
        System.out.println("Bogie Details");
        System.out.println("bogieId : "+this.bogieId);
        System.out.println("bogieType : "+this.bogieType);
        System.out.println("seatCapacity : "+this.seatCapacity);
        System.out.println("bogieNumber : "+this.bogieNumber);
        System.out.println("isAC : "+this.isAC);
        System.out.println("hasChargingPort : "+this.hasChargingPort);
        System.out.println("hasWifi : "+this.hasWifi);
        System.out.println("coachColor : "+this.coachColor);
        System.out.println("manufacturer : "+this.manufacturer);
        System.out.println("manufacturingYear : "+this.manufacturingYear);
        System.out.println("weight : "+this.weight);
        System.out.println("material : "+this.material);
        System.out.println("maintenanceStatus : "+this.maintenanceStatus);
        System.out.println("routeType : "+this.routeType);
        System.out.println("hasToilet : "+this.hasToilet);
        System.out.println("windowCount : "+this.windowCount);
        System.out.println("bogieCategory : "+this.bogieCategory);
        System.out.println("safetyRating : "+this.safetyRating);
        System.out.println("price : "+this.price);
        System.out.println("status : "+this.status);
    }
}