class Application {

    int appId;
    String appName;
    String developerName;
    String category;
    String version;
    double sizeMB;
    int downloads;
    double rating;
    int reviewCount;
    String releaseDate;
    boolean isFree;
    boolean hasAds;
    boolean hasInAppPurchase;
    String supportedOS;
    String languageSupport;
    int minimumAge;
    String lastUpdate;
    String appDescription;
    double revenue;
    String status;

    public Application(int appId,String appName,String developerName,String category,
    String version,double sizeMB,int downloads,double rating,int reviewCount,
    String releaseDate,boolean isFree,boolean hasAds,boolean hasInAppPurchase,
    String supportedOS,String languageSupport,int minimumAge,String lastUpdate,
    String appDescription,double revenue,String status){

        this.appId=appId;
        this.appName=appName;
        this.developerName=developerName;
        this.category=category;
        this.version=version;
        this.sizeMB=sizeMB;
        this.downloads=downloads;
        this.rating=rating;
        this.reviewCount=reviewCount;
        this.releaseDate=releaseDate;
        this.isFree=isFree;
        this.hasAds=hasAds;
        this.hasInAppPurchase=hasInAppPurchase;
        this.supportedOS=supportedOS;
        this.languageSupport=languageSupport;
        this.minimumAge=minimumAge;
        this.lastUpdate=lastUpdate;
        this.appDescription=appDescription;
        this.revenue=revenue;
        this.status=status;
    }

    public void getApplicationDetails(){

        System.out.println("------");
        System.out.println("Application Details");
        System.out.println("appId : "+this.appId);
        System.out.println("appName : "+this.appName);
        System.out.println("developerName : "+this.developerName);
        System.out.println("category : "+this.category);
        System.out.println("version : "+this.version);
        System.out.println("sizeMB : "+this.sizeMB);
        System.out.println("downloads : "+this.downloads);
        System.out.println("rating : "+this.rating);
        System.out.println("reviewCount : "+this.reviewCount);
        System.out.println("releaseDate : "+this.releaseDate);
        System.out.println("isFree : "+this.isFree);
        System.out.println("hasAds : "+this.hasAds);
        System.out.println("hasInAppPurchase : "+this.hasInAppPurchase);
        System.out.println("supportedOS : "+this.supportedOS);
        System.out.println("languageSupport : "+this.languageSupport);
        System.out.println("minimumAge : "+this.minimumAge);
        System.out.println("lastUpdate : "+this.lastUpdate);
        System.out.println("appDescription : "+this.appDescription);
        System.out.println("revenue : "+this.revenue);
        System.out.println("status : "+this.status);
    }
}