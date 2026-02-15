class AirPurifierExecutor {

    public static void main(String[] args) {

        String colour = AirPurifier.colour();
        System.out.println(colour);

        String brand = AirPurifier.brand();
        System.out.println(brand);

        String dimensions = AirPurifier.productDimensions();
        System.out.println(dimensions);

        String area = AirPurifier.floorArea();
        System.out.println(area);

        String noise = AirPurifier.noiseLevel();
        System.out.println(noise);

        String particle = AirPurifier.particleRetentionSize();
        System.out.println(particle);

        String controller = AirPurifier.controllerType();
        System.out.println(controller);

        String wattage = AirPurifier.wattage();
        System.out.println(wattage);

        String upc = AirPurifier.upc();
        System.out.println(upc);

        String filtration = AirPurifier.filtrationCapability();
        System.out.println(filtration);

        int year = AirPurifier.manufactureYear();
        System.out.println(year);

        String feature = AirPurifier.specialFeature();
        System.out.println(feature);

        String manufacturer = AirPurifier.manufacturer();
        System.out.println(manufacturer);

        String filterClass = AirPurifier.filterClass();
        System.out.println(filterClass);

        String country = AirPurifier.countryOfOrigin();
        System.out.println(country);

        String model = AirPurifier.modelNumber();
        System.out.println(model);

        String asin = AirPurifier.asin();
        System.out.println(asin);
    }
}
