class TabletExecutor {

    public static void main(String[] args) {

        String brand = Tablet.brand();
        System.out.println(brand);

        String model = Tablet.model();
        System.out.println(model);

        String display = Tablet.displaySize();
        System.out.println(display);

        String ram = Tablet.ram();
        System.out.println(ram);

        String storage = Tablet.storage();
        System.out.println(storage);

        String os = Tablet.operatingSystem();
        System.out.println(os);

        String country = Tablet.countryOfOrigin();
        System.out.println(country);
    }
}
