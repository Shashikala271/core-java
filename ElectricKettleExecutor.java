class ElectricKettleExecutor {

    public static void main(String[] args) {

        String brand = ElectricKettle.brand();
        System.out.println(brand);

        String colour = ElectricKettle.colour();
        System.out.println(colour);

        String capacity = ElectricKettle.capacity();
        System.out.println(capacity);

        String material = ElectricKettle.material();
        System.out.println(material);

        String wattage = ElectricKettle.wattage();
        System.out.println(wattage);

        String auto = ElectricKettle.autoShutOff();
        System.out.println(auto);

        String country = ElectricKettle.countryOfOrigin();
        System.out.println(country);
    }
}
