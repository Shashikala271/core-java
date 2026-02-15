class AirConditionerExecutor {

    public static void main(String[] args) {

        String brand = AirConditioner.brand();
        System.out.println(brand);

        String capacity = AirConditioner.capacity();
        System.out.println(capacity);

        String rating = AirConditioner.energyRating();
        System.out.println(rating);

        String inverter = AirConditioner.inverterTechnology();
        System.out.println(inverter);

        String cooling = AirConditioner.coolingCapacity();
        System.out.println(cooling);

        String refrigerant = AirConditioner.refrigerant();
        System.out.println(refrigerant);

        String country = AirConditioner.countryOfOrigin();
        System.out.println(country);
    }
}
