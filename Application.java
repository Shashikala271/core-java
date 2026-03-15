class Application {

    int appId;
    String appName;
    String developerName;
    String category;
    String version;
    String releaseDate;
    int downloads;
    double rating;
    int totalReviews;
    double appSize;
    boolean isFree;
    boolean hasAds;
    boolean hasInAppPurchases;
    String supportedOS;
    String lastUpdate;
    String contentRating;
    String languageSupport;
    String permissionsRequired;
    double price;
    String appStatus;

    public void getApplicationDetails(){

        System.out.println("-------");
        System.out.println("The Application details : ");
        System.out.println("The appName : "+this.appName);
        System.out.println("The developerName : "+this.developerName);
        System.out.println("The category : "+this.category);
        System.out.println("The version : "+this.version);
        System.out.println("The releaseDate : "+this.releaseDate);
        System.out.println("The downloads : "+this.downloads);
        System.out.println("The rating : "+this.rating);
        System.out.println("The totalReviews : "+this.totalReviews);
        System.out.println("The appSize : "+this.appSize);
        System.out.println("The isFree : "+this.isFree);
        System.out.println("The hasAds : "+this.hasAds);
        System.out.println("The hasInAppPurchases : "+this.hasInAppPurchases);
        System.out.println("The supportedOS : "+this.supportedOS);
        System.out.println("The lastUpdate : "+this.lastUpdate);
        System.out.println("The contentRating : "+this.contentRating);
        System.out.println("The languageSupport : "+this.languageSupport);
        System.out.println("The permissionsRequired : "+this.permissionsRequired);
        System.out.println("The price : "+this.price);
        System.out.println("The appStatus : "+this.appStatus);
    }
}