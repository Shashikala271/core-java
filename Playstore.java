class Playstore {

    static String appName;
    static String category;
    static double appSize;
    static double rating;
    static int downloads;
    static boolean isFree;
    static double price;
    static String developer;
    static String version;

    static boolean createApp(String name, String cat, double size,
                             double rate, int down, boolean free,
                             double pr, String dev, String ver) {

        boolean isAppCreated = false;

        boolean isNameValid = false;
        boolean isCategoryValid = false;
        boolean isSizeValid = false;
        boolean isRatingValid = false;
        boolean isDownloadsValid = false;
        boolean isDeveloperValid = false;
        boolean isVersionValid = false;

        if (name != null && !name.isEmpty()) {
            System.out.println("App Name validated successfully...");
            appName = name;
            isNameValid = true;
        } else {
            System.out.println("App Name is required...");
        }

        if (cat != null && !cat.isEmpty()) {
            System.out.println("Category validated successfully...");
            category = cat;
            isCategoryValid = true;
        } else {
            System.out.println("Category is required...");
        }

        if (size > 0) {
            System.out.println("App Size validated successfully...");
            appSize = size;
            isSizeValid = true;
        } else {
            System.out.println("App Size must be greater than 0...");
        }

        if (rate >= 0 && rate <= 5) {
            System.out.println("Rating validated successfully...");
            rating = rate;
            isRatingValid = true;
        } else {
            System.out.println("Rating must be between 0 and 5...");
        }

        if (down > 0) {
            System.out.println("Downloads validated successfully...");
            downloads = down;
            isDownloadsValid = true;
        } else {
            System.out.println("Downloads must be greater than 0...");
        }

        if (dev != null && !dev.isEmpty()) {
            System.out.println("Developer validated successfully...");
            developer = dev;
            isDeveloperValid = true;
        } else {
            System.out.println("Developer is required...");
        }

        if (ver != null && !ver.isEmpty()) {
            System.out.println("Version validated successfully...");
            version = ver;
            isVersionValid = true;
        } else {
            System.out.println("Version is required...");
        }

        isFree = free;   // boolean no need validation
        price = pr;      // price depends on free or paid

        if (isNameValid && isCategoryValid && isSizeValid &&
            isRatingValid && isDownloadsValid &&
            isDeveloperValid && isVersionValid) {

            isAppCreated = true;
        }

        return isAppCreated;
    }

    static void getAppDetails() {

        System.out.println("App Details:");
        System.out.println("App Name: " + appName);
        System.out.println("Category: " + category);
        System.out.println("App Size: " + appSize + " MB");
        System.out.println("Rating: " + rating);
        System.out.println("Downloads: " + downloads);
        System.out.println("Free App: " + isFree);
        System.out.println("Price: " + price);
        System.out.println("Developer: " + developer);
        System.out.println("Version: " + version);
    }
}