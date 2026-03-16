class Service {

    int serviceId;
    String serviceName;
    String serviceType;
    double price;
    int durationMinutes;
    String stylistName;
    boolean appointmentRequired;
    boolean homeServiceAvailable;
    boolean premiumService;
    String toolsUsed;
    String productBrand;
    int experienceYears;
    String genderCategory;
    String serviceCategory;
    int dailyBookings;
    int rating;
    String serviceLocation;
    String serviceTime;
    String customerType;
    String serviceStatus;

    public Service(int serviceId,String serviceName,String serviceType,
    double price,int durationMinutes,String stylistName,
    boolean appointmentRequired,boolean homeServiceAvailable,
    boolean premiumService,String toolsUsed,String productBrand,
    int experienceYears,String genderCategory,String serviceCategory,
    int dailyBookings,int rating,String serviceLocation,
    String serviceTime,String customerType,String serviceStatus){

        this.serviceId=serviceId;
        this.serviceName=serviceName;
        this.serviceType=serviceType;
        this.price=price;
        this.durationMinutes=durationMinutes;
        this.stylistName=stylistName;
        this.appointmentRequired=appointmentRequired;
        this.homeServiceAvailable=homeServiceAvailable;
        this.premiumService=premiumService;
        this.toolsUsed=toolsUsed;
        this.productBrand=productBrand;
        this.experienceYears=experienceYears;
        this.genderCategory=genderCategory;
        this.serviceCategory=serviceCategory;
        this.dailyBookings=dailyBookings;
        this.rating=rating;
        this.serviceLocation=serviceLocation;
        this.serviceTime=serviceTime;
        this.customerType=customerType;
        this.serviceStatus=serviceStatus;
    }

    public void getServiceDetails(){

        System.out.println("------ Service Details ------");
        System.out.println("serviceId : "+this.serviceId);
        System.out.println("serviceName : "+this.serviceName);
        System.out.println("serviceType : "+this.serviceType);
        System.out.println("price : "+this.price);
        System.out.println("durationMinutes : "+this.durationMinutes);
        System.out.println("stylistName : "+this.stylistName);
        System.out.println("appointmentRequired : "+this.appointmentRequired);
        System.out.println("homeServiceAvailable : "+this.homeServiceAvailable);
        System.out.println("premiumService : "+this.premiumService);
        System.out.println("toolsUsed : "+this.toolsUsed);
        System.out.println("productBrand : "+this.productBrand);
        System.out.println("experienceYears : "+this.experienceYears);
        System.out.println("genderCategory : "+this.genderCategory);
        System.out.println("serviceCategory : "+this.serviceCategory);
        System.out.println("dailyBookings : "+this.dailyBookings);
        System.out.println("rating : "+this.rating);
        System.out.println("serviceLocation : "+this.serviceLocation);
        System.out.println("serviceTime : "+this.serviceTime);
        System.out.println("customerType : "+this.customerType);
        System.out.println("serviceStatus : "+this.serviceStatus);
    }
}