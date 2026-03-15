class PlayStore {

    int storeId;
    String storeName;
    String companyName;
    String launchYear;
    int totalApps;
    int totalDownloads;
    String headquarters;
    String ceoName;
    String supportedPlatform;
    String storeVersion;
    boolean hasPaidApps;
    boolean hasFreeApps;
    boolean hasGames;
    boolean hasParentalControl;
    String defaultLanguage;
    String developerProgram;
    String updateFrequency;
    int ratingSystem;
    String securityLevel;
    double annualRevenue;
	Application app;

    public void getPlayStoreDetails(){

        System.out.println("-------");
        System.out.println("The PlayStore details : ");
        System.out.println("The storeName : "+this.storeName);
        System.out.println("The companyName : "+this.companyName);
        System.out.println("The launchYear : "+this.launchYear);
        System.out.println("The totalApps : "+this.totalApps);
        System.out.println("The totalDownloads : "+this.totalDownloads);
        System.out.println("The headquarters : "+this.headquarters);
        System.out.println("The ceoName : "+this.ceoName);
        System.out.println("The supportedPlatform : "+this.supportedPlatform);
        System.out.println("The storeVersion : "+this.storeVersion);
        System.out.println("The hasPaidApps : "+this.hasPaidApps);
        System.out.println("The hasFreeApps : "+this.hasFreeApps);
        System.out.println("The hasGames : "+this.hasGames);
        System.out.println("The hasParentalControl : "+this.hasParentalControl);
        System.out.println("The defaultLanguage : "+this.defaultLanguage);
        System.out.println("The developerProgram : "+this.developerProgram);
        System.out.println("The updateFrequency : "+this.updateFrequency);
        System.out.println("The ratingSystem : "+this.ratingSystem);
        System.out.println("The securityLevel : "+this.securityLevel);
        System.out.println("The annualRevenue : "+this.annualRevenue);
		app.getApplicationDetails();
    }
}