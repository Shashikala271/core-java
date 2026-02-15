class SealingMachineExecutor {

    public static void main(String[] args) {

        String brand = SealingMachine.brand();
        System.out.println(brand);

        String material = SealingMachine.material();
        System.out.println(material);

        String colour = SealingMachine.colour();
        System.out.println(colour);

        String dimension = SealingMachine.dimensions();
        System.out.println(dimension);

        String weight = SealingMachine.itemWeight();
        System.out.println(weight);

        String power = SealingMachine.powerSource();
        System.out.println(power);

        String manufacturer = SealingMachine.manufacturer();
        System.out.println(manufacturer);

        String country = SealingMachine.countryOfOrigin();
        System.out.println(country);

        int model = SealingMachine.modelNumber();
        System.out.println(model);

        String asin = SealingMachine.asin();
        System.out.println(asin);
    }
}
