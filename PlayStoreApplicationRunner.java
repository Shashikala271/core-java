class PlayStoreApplicationRunner {

    public static void main(String[] appinfo) {

        PlayStore playStore = new PlayStore();

        playStore.storeId = 1;
        playStore.storeName = "Google Play Store";
        playStore.companyName = "Google";
        playStore.launchYear = "2008";
        playStore.totalApps = 3000000;
        playStore.totalDownloads = 1000000000;
        playStore.headquarters = "California";
        playStore.ceoName = "Sundar Pichai";
        playStore.supportedPlatform = "Android";
        playStore.storeVersion = "36.0";
        playStore.hasPaidApps = true;
        playStore.hasFreeApps = true;
        playStore.hasGames = true;
        playStore.hasParentalControl = true;
        playStore.defaultLanguage = "English";
        playStore.developerProgram = "Google Play Developer";
        playStore.updateFrequency = "Weekly";
        playStore.ratingSystem = 5;
        playStore.securityLevel = "High";
        playStore.annualRevenue = 40000000000.0;

        


        Application app = new Application();
        playStore.app=app;
        app.appId = 101;
        app.appName = "WhatsApp";
        app.developerName = "Meta";
        app.category = "Communication";
        app.version = "2.24.1";
        app.releaseDate = "2009";
        app.downloads = 500000000;
        app.rating = 4.5;
        app.totalReviews = 10000000;
        app.appSize = 85.0;
        app.isFree = true;
        app.hasAds = false;
        app.hasInAppPurchases = false;
        app.supportedOS = "Android";
        app.lastUpdate = "2026";
        app.contentRating = "Everyone";
        app.languageSupport = "Multiple";
        app.permissionsRequired = "Camera, Contacts";
        app.price = 0.0;
        app.appStatus = "Active";

        playStore.getPlayStoreDetails();
    }
}