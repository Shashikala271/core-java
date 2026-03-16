class PlayStoreApplicationRunner {

    public static void main(String[] playst) {

        Application app = new Application(
        101,"WhatsApp",
        "Meta","Communication",
        "2.24.10",
        45.6,500,
        4.5,150000000,
        "2009",
        true,false,false,
        "Android",
        "Multi Language",
        12,
        "May 2024",
        "Messaging Application",
        500000000,
        "Active");

        PlayStore store = new PlayStore(
        1,"Google Play Store",
        "Google",
        "USA",
        3000000,
        100,
        "2012",
        "California",
        "play.google.com",
        "Sundar Pichai",
        true,true,true,true,
        "Android",
        10000,
        "support@google.com",
        50000000000.00,
        "High",
        "Running",
        app);

        store.getPlayStoreDetails();
    }
}