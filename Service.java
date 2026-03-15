class Service {

    int serviceId;
    String serviceName;
    String serviceCategory;
    int durationMinutes;
    double price;
    String stylistName;
    String equipmentUsed;
    boolean appointmentRequired;
    boolean homeServiceAvailable;
    boolean premiumService;
    boolean unisexService;
    String serviceDescription;
    String hairTypeSuitable;
    String skinTypeSuitable;
    int popularityRank;
    int totalCustomersPerDay;
    String serviceTiming;
    String serviceRoom;
    String serviceManager;
    String serviceStatus;

    public void getServiceDetails(){

        System.out.println("-------");
        System.out.println("The Service details : ");
        System.out.println("The serviceName : "+this.serviceName);
        System.out.println("The serviceCategory : "+this.serviceCategory);
        System.out.println("The durationMinutes : "+this.durationMinutes);
        System.out.println("The price : "+this.price);
        System.out.println("The stylistName : "+this.stylistName);
        System.out.println("The equipmentUsed : "+this.equipmentUsed);
        System.out.println("The appointmentRequired : "+this.appointmentRequired);
        System.out.println("The homeServiceAvailable : "+this.homeServiceAvailable);
        System.out.println("The premiumService : "+this.premiumService);
        System.out.println("The unisexService : "+this.unisexService);
        System.out.println("The serviceDescription : "+this.serviceDescription);
        System.out.println("The hairTypeSuitable : "+this.hairTypeSuitable);
        System.out.println("The skinTypeSuitable : "+this.skinTypeSuitable);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The totalCustomersPerDay : "+this.totalCustomersPerDay);
        System.out.println("The serviceTiming : "+this.serviceTiming);
        System.out.println("The serviceRoom : "+this.serviceRoom);
        System.out.println("The serviceManager : "+this.serviceManager);
        System.out.println("The serviceStatus : "+this.serviceStatus);
    }
}