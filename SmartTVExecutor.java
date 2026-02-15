class SmartTVExecutor {

    public static void main(String[] args) {

        String brand = SmartTV.brand();
        System.out.println(brand);

        String screen = SmartTV.screenSize();
        System.out.println(screen);

        String resolution = SmartTV.resolution();
        System.out.println(resolution);

        String display = SmartTV.displayType();
        System.out.println(display);

        String smart = SmartTV.smartFeatures();
        System.out.println(smart);

        String sound = SmartTV.soundOutput();
        System.out.println(sound);

        String country = SmartTV.countryOfOrigin();
        System.out.println(country);
    }
}
