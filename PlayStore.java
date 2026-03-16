class PlayStore {

    int storeId;
    String storeName;
    String companyName;
    String country;
    int totalApps;
    int totalDownloads;
    String launchYear;
    String headquarters;
    String website;
    String ceo;
    boolean hasGamesSection;
    boolean hasEducationApps;
    boolean hasKidsMode;
    boolean supportsAutoUpdate;
    String platform;
    int employees;
    String contactEmail;
    double annualRevenue;
    String securityLevel;
    String status;

    Application application;

    public PlayStore(int storeId,String storeName,String companyName,String country,
    int totalApps,int totalDownloads,String launchYear,String headquarters,
    String website,String ceo,boolean hasGamesSection,boolean hasEducationApps,
    boolean hasKidsMode,boolean supportsAutoUpdate,String platform,
    int employees,String contactEmail,double annualRevenue,
    String securityLevel,String status,Application application){

        this.storeId=storeId;
        this.storeName=storeName;
        this.companyName=companyName;
        this.country=country;
        this.totalApps=totalApps;
        this.totalDownloads=totalDownloads;
        this.launchYear=launchYear;
        this.headquarters=headquarters;
        this.website=website;
        this.ceo=ceo;
        this.hasGamesSection=hasGamesSection;
        this.hasEducationApps=hasEducationApps;
        this.hasKidsMode=hasKidsMode;
        this.supportsAutoUpdate=supportsAutoUpdate;
        this.platform=platform;
        this.employees=employees;
        this.contactEmail=contactEmail;
        this.annualRevenue=annualRevenue;
        this.securityLevel=securityLevel;
        this.status=status;
        this.application=application;
    }

    public void getPlayStoreDetails(){

        System.out.println("------");
        System.out.println("PlayStore Details");
        System.out.println("storeId : "+this.storeId);
        System.out.println("storeName : "+this.storeName);
        System.out.println("companyName : "+this.companyName);
        System.out.println("country : "+this.country);
        System.out.println("totalApps : "+this.totalApps);
        System.out.println("totalDownloads : "+this.totalDownloads);
        System.out.println("launchYear : "+this.launchYear);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("website : "+this.website);
        System.out.println("ceo : "+this.ceo);
        System.out.println("hasGamesSection : "+this.hasGamesSection);
        System.out.println("hasEducationApps : "+this.hasEducationApps);
        System.out.println("hasKidsMode : "+this.hasKidsMode);
        System.out.println("supportsAutoUpdate : "+this.supportsAutoUpdate);
        System.out.println("platform : "+this.platform);
        System.out.println("employees : "+this.employees);
        System.out.println("contactEmail : "+this.contactEmail);
        System.out.println("annualRevenue : "+this.annualRevenue);
        System.out.println("securityLevel : "+this.securityLevel);
        System.out.println("status : "+this.status);

        application.getApplicationDetails();
    }
}