class VacuumCleanerExecutor {

    public static void main(String[] args) {

        String brand = VacuumCleaner.brand();
        System.out.println(brand);

        String filter = VacuumCleaner.filterType();
        System.out.println(filter);

        String cordless = VacuumCleaner.isCordless();
        System.out.println(cordless);

        String capacity = VacuumCleaner.capacity();
        System.out.println(capacity);

        String wattage = VacuumCleaner.wattage();
        System.out.println(wattage);

        String suction = VacuumCleaner.maximumSuction();
        System.out.println(suction);

        String form = VacuumCleaner.formFactor();
        System.out.println(form);

        String colour = VacuumCleaner.colour();
        System.out.println(colour);

        String battery = VacuumCleaner.batteryLife();
        System.out.println(battery);

        String manufacturer = VacuumCleaner.manufacturer();
        System.out.println(manufacturer);

        int items = VacuumCleaner.numberOfItems();
        System.out.println(items);

        String controller = VacuumCleaner.controllerType();
        System.out.println(controller);

        String motor = VacuumCleaner.motorHorsepower();
        System.out.println(motor);

        String control = VacuumCleaner.controlMethod();
        System.out.println(control);

        String style = VacuumCleaner.style();
        System.out.println(style);

        int speeds = VacuumCleaner.numberOfSpeeds();
        System.out.println(speeds);

        String portable = VacuumCleaner.portable();
        System.out.println(portable);

        int powerLevels = VacuumCleaner.numberOfPowerLevels();
        System.out.println(powerLevels);

        String usage = VacuumCleaner.usage();
        System.out.println(usage);

        String maxHp = VacuumCleaner.maximumHorsepower();
        System.out.println(maxHp);

        String tech = VacuumCleaner.vacuumTechnology();
        System.out.println(tech);

        int year = VacuumCleaner.manufactureYear();
        System.out.println(year);

        String country = VacuumCleaner.countryOfOrigin();
        System.out.println(country);

        String model = VacuumCleaner.modelNumber();
        System.out.println(model);

        String asin = VacuumCleaner.asin();
        System.out.println(asin);
    }
}
